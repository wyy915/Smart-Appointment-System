package com.smart.hospital.web.controller.clinical;

import com.smart.hospital.common.result.CommonResponse;
import com.smart.hospital.common.result.PageResult;
import com.smart.hospital.dao.clinical.pojo.PreopImageFilePO;
import com.smart.hospital.dao.clinical.pojo.PreopImageRecordPO;
import com.smart.hospital.service.clinical.PreopImageService;
import com.smart.hospital.web.anotations.LoginRequired;
import com.smart.hospital.web.anotations.RoleRequired;
import com.smart.hospital.web.controller.clinical.convertor.PreopImageVOConvertor;
import com.smart.hospital.web.controller.clinical.vo.*;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("clinical/image")
@Api(tags = "术前影像接口")
@LoginRequired
@RoleRequired({"SURGEON", "CLINICAL_ENGINEER", "OPERATOR", "TEST_ENGINEER", "VIEWER"})
public class PreopImageController {

    @Autowired
    private PreopImageService preopImageService;

    @PostMapping("create")
    @ApiOperation("创建术前影像记录")
    @RoleRequired({"SURGEON", "CLINICAL_ENGINEER", "OPERATOR"})
    public CommonResponse<PreopImageRecordVO> create(@RequestBody @ApiParam("术前影像记录新增入参") PreopImageRecordReqVO reqVO) {
        PreopImageRecordPO po = preopImageService.createImageRecord(PreopImageVOConvertor.INSTANCE.recordReqToPO(reqVO));
        return CommonResponse.buildSuccess(PreopImageVOConvertor.INSTANCE.toRecordVO(po));
    }

    @PostMapping("update")
    @ApiOperation("更新术前影像记录")
    @RoleRequired({"SURGEON", "CLINICAL_ENGINEER", "OPERATOR"})
    public CommonResponse<PreopImageRecordVO> update(@RequestBody @ApiParam("术前影像记录修改入参") PreopImageRecordReqVO reqVO) {
        PreopImageRecordPO po = preopImageService.updateImageRecord(PreopImageVOConvertor.INSTANCE.recordReqToPO(reqVO));
        return CommonResponse.buildSuccess(PreopImageVOConvertor.INSTANCE.toRecordVO(po));
    }

    @GetMapping("detail")
    @ApiOperation("术前影像记录详情")
    public CommonResponse<PreopImageRecordVO> detail(@RequestParam("id") @ApiParam("影像记录ID") Long id) {
        return CommonResponse.buildSuccess(PreopImageVOConvertor.INSTANCE.toRecordVO(preopImageService.getImageRecordDetail(id)));
    }

    @GetMapping("list")
    @ApiOperation("术前影像记录列表")
    public CommonResponse<PageResult<PreopImageRecordVO>> list(PreopImageRecordQueryReqVO reqVO) {
        PageResult<PreopImageRecordPO> pageResult = preopImageService.queryImageRecordList(
                reqVO.getCaseId(), reqVO.getPatientId(), reqVO.getModality(), reqVO.getStatus(), reqVO.getKeywords(),
                reqVO.getPageNo(), reqVO.getPageSize());
        List<PreopImageRecordVO> result = PreopImageVOConvertor.INSTANCE.toRecordVOS(pageResult.getResult());
        return CommonResponse.buildSuccess(PageResult.buildByResult(
                pageResult.getTotalSize(), pageResult.getPageSize(), pageResult.getPageNumber(), result
        ));
    }

    @PostMapping("file/create")
    @ApiOperation("新增术前影像文件")
    @RoleRequired({"SURGEON", "CLINICAL_ENGINEER", "OPERATOR"})
    public CommonResponse<PreopImageFileVO> createFile(@RequestBody @ApiParam("术前影像文件新增入参") PreopImageFileReqVO reqVO) {
        PreopImageFilePO po = preopImageService.createImageFile(PreopImageVOConvertor.INSTANCE.fileReqToPO(reqVO));
        return CommonResponse.buildSuccess(PreopImageVOConvertor.INSTANCE.toFileVO(po));
    }

    @GetMapping("file/detail")
    @ApiOperation("术前影像文件详情")
    public CommonResponse<PreopImageFileVO> fileDetail(@RequestParam("id") @ApiParam("影像文件ID") Long id) {
        return CommonResponse.buildSuccess(PreopImageVOConvertor.INSTANCE.toFileVO(preopImageService.getImageFileDetail(id)));
    }

    @GetMapping("file/list")
    @ApiOperation("术前影像文件列表")
    public CommonResponse<List<PreopImageFileVO>> fileList(@RequestParam("imageRecordId") @ApiParam("影像记录ID") Long imageRecordId) {
        return CommonResponse.buildSuccess(PreopImageVOConvertor.INSTANCE.toFileVOS(preopImageService.queryImageFileList(imageRecordId)));
    }

    @PostMapping("file/upload")
    @ApiOperation("上传术前影像文件")
    @RoleRequired({"SURGEON", "CLINICAL_ENGINEER", "OPERATOR"})
    public CommonResponse<PreopImageFileVO> uploadFile(@RequestPart("file") MultipartFile file,
                                                       @RequestParam("imageRecordId") @ApiParam("影像记录ID") Long imageRecordId,
                                                       @RequestParam("fileType") @ApiParam("文件类型") String fileType,
                                                       @RequestParam(value = "uploadedBy", required = false) @ApiParam("上传人用户ID") Long uploadedBy,
                                                       @RequestParam(value = "sliceCount", required = false) @ApiParam("切片数量") Integer sliceCount) {
        PreopImageFilePO requestPO = new PreopImageFilePO();
        requestPO.setImageRecordId(imageRecordId);
        requestPO.setFileType(fileType);
        requestPO.setUploadedBy(uploadedBy);
        requestPO.setSliceCount(sliceCount);
        PreopImageFilePO po = preopImageService.uploadImageFile(file, requestPO);
        return CommonResponse.buildSuccess(PreopImageVOConvertor.INSTANCE.toFileVO(po));
    }
}
