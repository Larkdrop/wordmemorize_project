package com.cskaoyan.wordmemorize.controller.admin;

import com.cskaoyan.wordmemorize.auth.SaAdminCheckPermission;
import com.cskaoyan.wordmemorize.auth.StpKit;
import com.cskaoyan.wordmemorize.common.result.Result;
import com.cskaoyan.wordmemorize.dto.admin.PageDTO;
import com.cskaoyan.wordmemorize.dto.admin.ReviewTopicDTO;
import com.cskaoyan.wordmemorize.dto.admin.VocDTO;
import com.cskaoyan.wordmemorize.request.TopicCommand;
import com.cskaoyan.wordmemorize.request.VocPageRequest;
import com.cskaoyan.wordmemorize.service.TopicService;
//import org.apache.shiro.authz.annotation.RequiresPermissions;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.apache.commons.io.IOUtils;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.net.URLEncoder;

//@Tag(name = "后台管理-物料管理-题目管理相关接口")
//@RequestMapping("admin")
//@RestController
//public class AdminTopicController {
//
//    @Resource
//    TopicService topicService;
//    @Operation(summary = "*检查物料管理-单词管理中的所有单词中是否包含当前单词",
//            description = "主要用于物料管理-题目管理",
//            responses = {
//                    @ApiResponse(
//                            responseCode = "200",
//                            description = "登出成功"
//
//                    ),
//                    @ApiResponse(responseCode = "500",
//                            description = "请求失败"
//                    )
//            }
//
//    )
//    @GetMapping("topic/word")
//    @SaAdminCheckPermission("admin:topic:update")
//    public Result<VocDTO> checkWord(@Parameter(description = "当前待检查的单词") String word) {
//        VocDTO vocDTO = topicService.checkWord(word);
//        return Result.ok(vocDTO);
//    }
//
//    @Operation(summary = "****获取单选题列表",
//            description = "主要用于物料管理-题目管理",
//            responses = {
//                    @ApiResponse(
//                            responseCode = "200",
//                            description = "登出成功"
//
//                    ),
//                    @ApiResponse(responseCode = "500",
//                            description = "请求失败"
//                    )
//            }
//
//    )
//    @GetMapping("topic/singleChoice/list")
//    @SaAdminCheckPermission("admin:topic:search")
//    public Result<PageDTO<ReviewTopicDTO>> getSingleChoiceTopicList(VocPageRequest vocPageRequest) {
//        PageDTO<ReviewTopicDTO> topics = topicService.getSingleChoicePage(vocPageRequest);
//        return Result.ok(topics);
//    }
//
//    @Operation(summary = "***获取选词填空题列表",
//            description = "主要用于物料管理-题目管理",
//            responses = {
//                    @ApiResponse(
//                            responseCode = "200",
//                            description = "登出成功"
//
//                    ),
//                    @ApiResponse(responseCode = "500",
//                            description = "请求失败"
//                    )
//            }
//
//    )
//    @GetMapping("topic/fillWord/list")
//    @SaAdminCheckPermission("admin:topic:search")
//    public Result<PageDTO<ReviewTopicDTO>> getFillWordTopicList(VocPageRequest vocPageRequest) {
//        PageDTO<ReviewTopicDTO> topics = topicService.getFillWordPage(vocPageRequest);
//        return Result.ok(topics);
//    }
//
//    @Operation(summary = "***添加题目",
//            description = "主要用于物料管理-题目管理",
//            responses = {
//                    @ApiResponse(
//                            responseCode = "200",
//                            description = "登出成功"
//
//                    ),
//                    @ApiResponse(responseCode = "500",
//                            description = "请求失败"
//                    )
//            }
//
//    )
//    @PostMapping("topic")
//    @SaAdminCheckPermission("admin:topic:add")
//    public Result addTopic(@RequestBody TopicCommand command) {
//        topicService.addTopic(command);
//        return Result.ok();
//    }
//
//    @Operation(summary = "***获取单个指定题目",
//            description = "主要用于物料管理-题目管理",
//            responses = {
//                    @ApiResponse(
//                            responseCode = "200",
//                            description = "登出成功"
//
//                    ),
//                    @ApiResponse(responseCode = "500",
//                            description = "请求失败"
//                    )
//            }
//
//    )
//    @GetMapping("topic")
//    @SaAdminCheckPermission("admin:topic:search")
//    public Result<ReviewTopicDTO> getTopic(@Parameter(description = "题目id") Long topicId) {
//        ReviewTopicDTO topic = topicService.getTopic(topicId);
//        return Result.ok(topic);
//    }
//
//    @Operation(summary = "****修改题目",
//            description = "主要用于物料管理-题目管理",
//            responses = {
//                    @ApiResponse(
//                            responseCode = "200",
//                            description = "登出成功"
//
//                    ),
//                    @ApiResponse(responseCode = "500",
//                            description = "请求失败"
//                    )
//            }
//
//    )
//    @PutMapping("topic")
//    @SaAdminCheckPermission("admin:topic:update")
//    public Result updateTopic(@RequestBody TopicCommand command) {
//        topicService.updateTopic(command);
//        return Result.ok();
//    }
//
//    @Operation(summary = "***删除单个指定题目",
//            description = "主要用于物料管理-题目管理",
//            responses = {
//                    @ApiResponse(
//                            responseCode = "200",
//                            description = "登出成功"
//
//                    ),
//                    @ApiResponse(responseCode = "500",
//                            description = "请求失败"
//                    )
//            }
//
//    )
//    @DeleteMapping("topic/{topicId}")
//    @SaAdminCheckPermission("admin:topic:delete")
//    public Result deleteTopic(@PathVariable Long topicId, Integer topicType) {
//        topicService.deleteTopic(topicId, topicType);
//        return Result.ok();
//    }
//
//    @Operation(summary = "***删除选词填空题的单个指定小题",
//            description = "主要用于物料管理-题目管理",
//            responses = {
//                    @ApiResponse(
//                            responseCode = "200",
//                            description = "登出成功"
//
//                    ),
//                    @ApiResponse(responseCode = "500",
//                            description = "请求失败"
//                    )
//            }
//
//    )
//    @DeleteMapping("subtopic/{id}")
//    @SaAdminCheckPermission("admin:topic:delete")
//    public Result deleteReviewSubTopic(@PathVariable("id") Long id) {
//        topicService.deleteSubTopic(id);
//        return Result.ok();
//    }
//
//    @Operation(summary = "**删除单选题的选项或者选词填空题的干扰项",
//            description = "主要用于物料管理-题目管理",
//            responses = {
//                    @ApiResponse(
//                            responseCode = "200",
//                            description = "登出成功"
//
//                    ),
//                    @ApiResponse(responseCode = "500",
//                            description = "请求失败"
//                    )
//            }
//
//    )
//    @DeleteMapping("topic/option/{id}")
//    @SaAdminCheckPermission("admin:topic:delete")
//    public Result deleteTopicOption(@PathVariable("id") Long id) {
//        topicService.deleteTopicOption(id);
//        return Result.ok();
//    }
//
//    @Operation(summary = "*下载题目类型对应的Excel模版文件",
//            description = "主要用于物料管理-题目管理",
//            responses = {
//                    @ApiResponse(
//                            responseCode = "200",
//                            description = "登出成功"
//
//                    ),
//                    @ApiResponse(responseCode = "500",
//                            description = "请求失败"
//                    )
//            }
//
//    )
//    @GetMapping("topic/template/{type}")
//    public ResponseEntity<byte[]> downloadTemplate(@Parameter(description = "模版文件类型")@PathVariable("type") String type) throws IOException {
//        // 使用ClassPathResource读取资源文件
//
//        ClassPathResource resource = null;
//
//        if ("single".equals(type)) {
//            resource  = new ClassPathResource("templates/单选题模版.xlsx");
//        } else if ("fill".equals(type)) {
//            resource = new ClassPathResource("templates/填空题模版.xlsx");
//        }
//        // 检查文件是否存在
//        if (resource == null || !resource.exists()) {
//            return ResponseEntity.notFound().build();
//        }
//
//        // 读取文件内容
//        InputStream inputStream = resource.getInputStream();
//        byte[] fileBytes = IOUtils.toByteArray(inputStream);
//
//        // 设置响应头
//        HttpHeaders headers = new HttpHeaders();
//        headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
//        headers.setContentDispositionFormData("attachment",
//                URLEncoder.encode(resource.getFilename(), "UTF-8"));
//
//        return ResponseEntity.ok()
//                .headers(headers)
//                .body(fileBytes);
//    }
//
//    @Operation(summary = "****验证上传题目的Excel文件内容",
//            description = "主要用于物料管理-题目管理",
//            responses = {
//                    @ApiResponse(
//                            responseCode = "200",
//                            description = "登出成功"
//
//                    ),
//                    @ApiResponse(responseCode = "500",
//                            description = "请求失败"
//                    )
//            }
//
//    )
//    @PostMapping("/topic/excel/validation/{type}")
//    @SaAdminCheckPermission("admin:voc:excel:upload")
//    public Result topicExcelVerify(@PathVariable("type")String type, @RequestParam("file") MultipartFile file) throws IOException {
//        topicService.topicExcelValidate(type, file);
//        return Result.ok();
//    }
//
//    @Operation(summary = "****上传单选题目的Excel文件内容",
//            description = "主要用于物料管理-题目管理",
//            responses = {
//                    @ApiResponse(
//                            responseCode = "200",
//                            description = "登出成功"
//
//                    ),
//                    @ApiResponse(responseCode = "500",
//                            description = "请求失败"
//                    )
//            }
//
//    )
//    @PostMapping("/topic/singleChoice")
//    @SaAdminCheckPermission("admin:voc:excel:upload")
//    public Result uploadSingChoiceExcel(@RequestParam("file") MultipartFile file) throws IOException {
//        Long employeeId = StpKit.ADMIN.getLoginIdAsLong();
//        topicService.addSinleChoiceExcel(file, employeeId);
//        return Result.ok();
//    }
//
//    @Operation(summary = "****上传选词填空题目的Excel文件内容",
//            description = "主要用于物料管理-题目管理",
//            responses = {
//                    @ApiResponse(
//                            responseCode = "200",
//                            description = "登出成功"
//
//                    ),
//                    @ApiResponse(responseCode = "500",
//                            description = "请求失败"
//                    )
//            }
//
//    )
//    @PostMapping("/topic/fillWord")
//    @SaAdminCheckPermission("admin:voc:excel:upload")
//    public Result uploadFillWorldExcel(@RequestParam("file") MultipartFile file) throws IOException {
//        Long employeeId = StpKit.ADMIN.getLoginIdAsLong();
//        topicService.addFillWordExcel(file, employeeId);
//        return Result.ok();
//    }
//}
