package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-11-18 18:38:00
 */
public class FulfillmentReportInfoDTO extends AlipayObject {

	private static final long serialVersionUID = 5184897625846974827L;

	/**
	 * 文件流OSS上传接口返回的fileId
	 */
	@ApiField("file_id")
	private String fileId;

	/**
	 * null
	 */
	@ApiListField("item_infos")
	@ApiField("fulfillment_item_info_d_t_o")
	private List<FulfillmentItemInfoDTO> itemInfos;

	/**
	 * 多预约人场景使用
	 */
	@ApiField("patient_id")
	private String patientId;

	/**
	 * 样本编码，
样本编码和商品信息二选一必填
	 */
	@ApiField("sample_code")
	private String sampleCode;

	public String getFileId() {
		return this.fileId;
	}
	public void setFileId(String fileId) {
		this.fileId = fileId;
	}

	public List<FulfillmentItemInfoDTO> getItemInfos() {
		return this.itemInfos;
	}
	public void setItemInfos(List<FulfillmentItemInfoDTO> itemInfos) {
		this.itemInfos = itemInfos;
	}

	public String getPatientId() {
		return this.patientId;
	}
	public void setPatientId(String patientId) {
		this.patientId = patientId;
	}

	public String getSampleCode() {
		return this.sampleCode;
	}
	public void setSampleCode(String sampleCode) {
		this.sampleCode = sampleCode;
	}

}
