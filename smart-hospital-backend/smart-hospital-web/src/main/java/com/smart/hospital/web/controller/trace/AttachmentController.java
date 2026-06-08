package com.smart.hospital.web.controller.trace;

import com.smart.hospital.common.result.CommonResponse;
import com.smart.hospital.common.result.PageResult;
import com.smart.hospital.dao.trace.pojo.AttachmentManifestPO;
import com.smart.hospital.service.trace.AttachmentManifestService;
import com.smart.hospital.web.anotations.LoginRequired;
import com.smart.hospital.web.anotations.RoleRequired;
import com.smart.hospital.web.controller.trace.convertor.AttachmentManifestVOConvertor;
import com.smart.hospital.web.controller.trace.vo.AttachmentManifestQueryReqVO;
import com.smart.hospital.web.controller.trace.vo.AttachmentManifestReqVO;
import com.smart.hospital.web.controller.trace.vo.AttachmentManifestVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("trace/attachment")
@Api(tags = "通用附件接口")
@LoginRequired
@RoleRequired({"SURGEON", "CLINICAL_ENGINEER", "TEST_ENGINEER", "VIEWER"})
public class AttachmentController {

    @Autowired
    private AttachmentManifestService attachmentManifestService;

    @PostMapping("create")
    @ApiOperation("新增附件登记")
    @RoleRequired({"SURGEON", "CLINICAL_ENGINEER", "OPERATOR"})
    public CommonResponse<AttachmentManifestVO> create(@RequestBody @ApiParam("附件登记新增入参") AttachmentManifestReqVO reqVO) {
        AttachmentManifestPO po = attachmentManifestService.createAttachment(AttachmentManifestVOConvertor.INSTANCE.reqToPO(reqVO));
        return CommonResponse.buildSuccess(AttachmentManifestVOConvertor.INSTANCE.toVO(po));
    }

    @GetMapping("detail")
    @ApiOperation("附件详情")
    public CommonResponse<AttachmentManifestVO> detail(@RequestParam("id") @ApiParam("附件ID") Long id) {
        return CommonResponse.buildSuccess(AttachmentManifestVOConvertor.INSTANCE.toVO(attachmentManifestService.getAttachmentDetail(id)));
    }

    @GetMapping("list")
    @ApiOperation("附件列表")
    public CommonResponse<PageResult<AttachmentManifestVO>> list(AttachmentManifestQueryReqVO reqVO) {
        PageResult<AttachmentManifestPO> pageResult = attachmentManifestService.queryAttachmentList(
                reqVO.getBusinessType(), reqVO.getBusinessId(), reqVO.getVersionType(), reqVO.getVersionId(),
                reqVO.getFileType(), reqVO.getUploadedBy(), reqVO.getPageNo(), reqVO.getPageSize());
        List<AttachmentManifestVO> result = AttachmentManifestVOConvertor.INSTANCE.toVOS(pageResult.getResult());
        return CommonResponse.buildSuccess(PageResult.buildByResult(
                pageResult.getTotalSize(), pageResult.getPageSize(), pageResult.getPageNumber(), result
        ));
    }

    @PostMapping("upload")
    @ApiOperation("上传附件并登记")
    @RoleRequired({"SURGEON", "CLINICAL_ENGINEER", "OPERATOR"})
    public CommonResponse<AttachmentManifestVO> upload(@RequestPart("file") MultipartFile file,
                                                       @RequestParam("businessType") @ApiParam("业务类型") String businessType,
                                                       @RequestParam("businessId") @ApiParam("业务ID") Long businessId,
                                                       @RequestParam(value = "versionType", required = false) @ApiParam("版本类型") String versionType,
                                                       @RequestParam(value = "versionId", required = false) @ApiParam("版本ID") Long versionId,
                                                       @RequestParam("fileType") @ApiParam("文件类型") String fileType,
                                                       @RequestParam(value = "uploadedBy", required = false) @ApiParam("上传人用户ID") Long uploadedBy,
                                                       @RequestParam(value = "visibility", required = false) @ApiParam("可见性") Integer visibility) {
        AttachmentManifestPO requestPO = new AttachmentManifestPO();
        requestPO.setBusinessType(businessType);
        requestPO.setBusinessId(businessId);
        requestPO.setVersionType(versionType);
        requestPO.setVersionId(versionId);
        requestPO.setFileType(fileType);
        requestPO.setUploadedBy(uploadedBy);
        requestPO.setVisibility(visibility);
        AttachmentManifestPO po = attachmentManifestService.uploadAttachment(file, requestPO);
        return CommonResponse.buildSuccess(AttachmentManifestVOConvertor.INSTANCE.toVO(po));
    }
}
