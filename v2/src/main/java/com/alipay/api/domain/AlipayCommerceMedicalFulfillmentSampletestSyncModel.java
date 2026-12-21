package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * ISV同步样本检测子单信息
 *
 * @author auto create
 * @since 1.0, 2026-12-08 09:53:03
 */
public class AlipayCommerceMedicalFulfillmentSampletestSyncModel extends AlipayObject {

	private static final long serialVersionUID = 5759571256142756731L;

	/**
	 * 履约单号
	 */
	@ApiField("fulfillment_id")
	private String fulfillmentId;

	/**
	 * 可传输实验室信息，由支付宝侧定义json格式
	 */
	@ApiField("laboratory_info")
	private LaboratoryInfo laboratoryInfo;

	/**
	 * 关联订单号
	 */
	@ApiField("out_biz_no")
	private String outBizNo;

	/**
	 * 样本编码
	 */
	@ApiField("sample_code")
	private String sampleCode;

	/**
	 * 事件数据
1、居家检测单状态上传状态为（待提交:WAIT_ACCEPT
已提交:ACCEPTED
待检验中:TESTING
已完成:DONE
已退单:CANCELED）
2、骑手上门上传状态为（已绑定:BOUND
收样检查:SAMPLE_RECEIPT_CHECK
样本处理:SAMPLE_PROCESSING
上机检测:MACHINE_TESTING
上结果审核:RESULT_REVIEW
修改
）
	 */
	@ApiField("sample_status")
	private String sampleStatus;

	/**
	 * 样本状态变更时间，格式：yyyy-MM-dd hh:mm:ss
	 */
	@ApiField("sample_status_time")
	private String sampleStatusTime;

	/**
	 * 履约类型
	 */
	@ApiField("type")
	private String type;

	public String getFulfillmentId() {
		return this.fulfillmentId;
	}
	public void setFulfillmentId(String fulfillmentId) {
		this.fulfillmentId = fulfillmentId;
	}

	public LaboratoryInfo getLaboratoryInfo() {
		return this.laboratoryInfo;
	}
	public void setLaboratoryInfo(LaboratoryInfo laboratoryInfo) {
		this.laboratoryInfo = laboratoryInfo;
	}

	public String getOutBizNo() {
		return this.outBizNo;
	}
	public void setOutBizNo(String outBizNo) {
		this.outBizNo = outBizNo;
	}

	public String getSampleCode() {
		return this.sampleCode;
	}
	public void setSampleCode(String sampleCode) {
		this.sampleCode = sampleCode;
	}

	public String getSampleStatus() {
		return this.sampleStatus;
	}
	public void setSampleStatus(String sampleStatus) {
		this.sampleStatus = sampleStatus;
	}

	public String getSampleStatusTime() {
		return this.sampleStatusTime;
	}
	public void setSampleStatusTime(String sampleStatusTime) {
		this.sampleStatusTime = sampleStatusTime;
	}

	public String getType() {
		return this.type;
	}
	public void setType(String type) {
		this.type = type;
	}

}
