package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 获取mrtc家医视频呼叫跳转链接接口
 *
 * @author auto create
 * @since 1.0, 2026-11-30 17:48:03
 */
public class AlipayCommerceMedicalHdfhealthteamGetvediojumpurlQueryModel extends AlipayObject {

	private static final long serialVersionUID = 2439282158486964931L;

	/**
	 * 外部渠道标识
	 */
	@ApiField("channel")
	private String channel;

	/**
	 * 渠道入口信息
	 */
	@ApiField("chinfo")
	private String chinfo;

	/**
	 * 加密外部患者id
	 */
	@ApiField("encrypt_out_patientid")
	private String encryptOutPatientid;

	/**
	 * 加密外部userid
	 */
	@ApiField("encrypt_outuserid")
	private String encryptOutuserid;

	/**
	 * 后续策略链路
	 */
	@ApiField("entry")
	private String entry;

	/**
	 * 履约单id
	 */
	@ApiField("fulfillment_id")
	private String fulfillmentId;

	/**
	 * 必填；当前好大夫用户 ID。
	 */
	@ApiField("hdfuserid")
	private String hdfuserid;

	/**
	 * 查询类型
	 */
	@ApiField("inquiry_model")
	private String inquiryModel;

	/**
	 * 好大夫患者id
	 */
	@ApiField("patient_id")
	private String patientId;

	/**
	 * 子渠道
	 */
	@ApiField("sub_channel")
	private String subChannel;

	public String getChannel() {
		return this.channel;
	}
	public void setChannel(String channel) {
		this.channel = channel;
	}

	public String getChinfo() {
		return this.chinfo;
	}
	public void setChinfo(String chinfo) {
		this.chinfo = chinfo;
	}

	public String getEncryptOutPatientid() {
		return this.encryptOutPatientid;
	}
	public void setEncryptOutPatientid(String encryptOutPatientid) {
		this.encryptOutPatientid = encryptOutPatientid;
	}

	public String getEncryptOutuserid() {
		return this.encryptOutuserid;
	}
	public void setEncryptOutuserid(String encryptOutuserid) {
		this.encryptOutuserid = encryptOutuserid;
	}

	public String getEntry() {
		return this.entry;
	}
	public void setEntry(String entry) {
		this.entry = entry;
	}

	public String getFulfillmentId() {
		return this.fulfillmentId;
	}
	public void setFulfillmentId(String fulfillmentId) {
		this.fulfillmentId = fulfillmentId;
	}

	public String getHdfuserid() {
		return this.hdfuserid;
	}
	public void setHdfuserid(String hdfuserid) {
		this.hdfuserid = hdfuserid;
	}

	public String getInquiryModel() {
		return this.inquiryModel;
	}
	public void setInquiryModel(String inquiryModel) {
		this.inquiryModel = inquiryModel;
	}

	public String getPatientId() {
		return this.patientId;
	}
	public void setPatientId(String patientId) {
		this.patientId = patientId;
	}

	public String getSubChannel() {
		return this.subChannel;
	}
	public void setSubChannel(String subChannel) {
		this.subChannel = subChannel;
	}

}
