package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 数字政务办件通知
 *
 * @author auto create
 * @since 1.0, 2026-12-17 14:48:05
 */
public class AlipayEcoCityserviceGovcaseProgressSyncModel extends AlipayObject {

	private static final long serialVersionUID = 3284633536598937724L;

	/**
	 * 光华平台服务上架服务编号；不传取机构配置
	 */
	@ApiField("app_code")
	private String appCode;

	/**
	 * 发起来源 XIAOZHENG（晓政侧）/ INSTITUTION（默认）
	 */
	@ApiField("biz_source")
	private String bizSource;

	/**
	 * ；sm3 方式必填；机构入驻配置要求「证件号+姓名」模式时必传；须加密后传输
	 */
	@ApiField("cert_name")
	private String certName;

	/**
	 * 默认 01（身份证）
	 */
	@ApiField("cert_type")
	private String certType;

	/**
	 * 证件号，须加密后传输（encrypt_type 指定 md5/sm3），平台撞库
	 */
	@ApiField("certificate_number")
	private String certificateNumber;

	/**
	 * 办件创建时间 yyyy-MM-dd HH:mm:ss
	 */
	@ApiField("create_time")
	private String createTime;

	/**
	 *  md5 / sm3；传 certificate_number 时必填
	 */
	@ApiField("encrypt_type")
	private String encryptType;

	/**
	 * 业务标记信息；平台不做结构校验，落库与履约透传
	 */
	@ApiField("ext_info")
	private String extInfo;

	/**
	 * 行业编号；不传取机构配置默认值
	 */
	@ApiField("industry_id")
	private String industryId;

	/**
	 * 定位机构及其模板/承接配置
	 */
	@ApiField("institution_code")
	private String institutionCode;

	/**
	 * 定位对应服务
	 */
	@ApiField("item_code")
	private String itemCode;

	/**
	 * 主枚举
	 */
	@ApiField("main_status")
	private String mainStatus;

	/**
	 * ，平台撞库匹配用户
	 */
	@ApiField("mobile")
	private String mobile;

	/**
	 * 光华消息模板 id（数字型），业务经理提供；须为机构已在光华配置且审核通过的可用模板（参数语义参考 alipay.eco.cityservice.message.send 同名字段）
	 */
	@ApiField("msg_type")
	private String msgType;

	/**
	 * 支付宝 openid，推荐新接入使用
	 */
	@ApiField("open_id")
	private String openId;

	/**
	 * 办件编号，机构侧唯一；同一办件全生命周期不变，幂等与状态推进主键
	 */
	@ApiField("out_order_no")
	private String outOrderNo;

	/**
	 * 行政区划代码（民政部国标码）
	 */
	@ApiField("region_code")
	private String regionCode;

	/**
	 * 晓政侧 traceId，消息回跳晓政时透传
	 */
	@ApiField("source_trace_id")
	private String sourceTraceId;

	/**
	 * 二级状态
	 */
	@ApiField("sub_status")
	private String subStatus;

	/**
	 * 模版信息
	 */
	@ApiField("template_info")
	private GovCaseTemplateInfo templateInfo;

	/**
	 * 状态更新时间；每次变更必须更新，平台据此判断先后、拒绝乱序
	 */
	@ApiField("update_time")
	private String updateTime;

	/**
	 * 支付宝 userId，直发不撞库
	 */
	@ApiField("user_id")
	private String userId;

	/**
	 * 业务流水号，接入方自行生成、保证唯一（≤64 位）且每次回传均需变化；用于保证消息唯一性、防止消息重复推送，平台与光华按此幂等
	 */
	@ApiField("uuid")
	private String uuid;

	public String getAppCode() {
		return this.appCode;
	}
	public void setAppCode(String appCode) {
		this.appCode = appCode;
	}

	public String getBizSource() {
		return this.bizSource;
	}
	public void setBizSource(String bizSource) {
		this.bizSource = bizSource;
	}

	public String getCertName() {
		return this.certName;
	}
	public void setCertName(String certName) {
		this.certName = certName;
	}

	public String getCertType() {
		return this.certType;
	}
	public void setCertType(String certType) {
		this.certType = certType;
	}

	public String getCertificateNumber() {
		return this.certificateNumber;
	}
	public void setCertificateNumber(String certificateNumber) {
		this.certificateNumber = certificateNumber;
	}

	public String getCreateTime() {
		return this.createTime;
	}
	public void setCreateTime(String createTime) {
		this.createTime = createTime;
	}

	public String getEncryptType() {
		return this.encryptType;
	}
	public void setEncryptType(String encryptType) {
		this.encryptType = encryptType;
	}

	public String getExtInfo() {
		return this.extInfo;
	}
	public void setExtInfo(String extInfo) {
		this.extInfo = extInfo;
	}

	public String getIndustryId() {
		return this.industryId;
	}
	public void setIndustryId(String industryId) {
		this.industryId = industryId;
	}

	public String getInstitutionCode() {
		return this.institutionCode;
	}
	public void setInstitutionCode(String institutionCode) {
		this.institutionCode = institutionCode;
	}

	public String getItemCode() {
		return this.itemCode;
	}
	public void setItemCode(String itemCode) {
		this.itemCode = itemCode;
	}

	public String getMainStatus() {
		return this.mainStatus;
	}
	public void setMainStatus(String mainStatus) {
		this.mainStatus = mainStatus;
	}

	public String getMobile() {
		return this.mobile;
	}
	public void setMobile(String mobile) {
		this.mobile = mobile;
	}

	public String getMsgType() {
		return this.msgType;
	}
	public void setMsgType(String msgType) {
		this.msgType = msgType;
	}

	public String getOpenId() {
		return this.openId;
	}
	public void setOpenId(String openId) {
		this.openId = openId;
	}

	public String getOutOrderNo() {
		return this.outOrderNo;
	}
	public void setOutOrderNo(String outOrderNo) {
		this.outOrderNo = outOrderNo;
	}

	public String getRegionCode() {
		return this.regionCode;
	}
	public void setRegionCode(String regionCode) {
		this.regionCode = regionCode;
	}

	public String getSourceTraceId() {
		return this.sourceTraceId;
	}
	public void setSourceTraceId(String sourceTraceId) {
		this.sourceTraceId = sourceTraceId;
	}

	public String getSubStatus() {
		return this.subStatus;
	}
	public void setSubStatus(String subStatus) {
		this.subStatus = subStatus;
	}

	public GovCaseTemplateInfo getTemplateInfo() {
		return this.templateInfo;
	}
	public void setTemplateInfo(GovCaseTemplateInfo templateInfo) {
		this.templateInfo = templateInfo;
	}

	public String getUpdateTime() {
		return this.updateTime;
	}
	public void setUpdateTime(String updateTime) {
		this.updateTime = updateTime;
	}

	public String getUserId() {
		return this.userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getUuid() {
		return this.uuid;
	}
	public void setUuid(String uuid) {
		this.uuid = uuid;
	}

}
