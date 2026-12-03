package com.alipay.api.domain;

import java.util.Date;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 商户二级进件数据同步
 *
 * @author auto create
 * @since 1.0, 2026-11-30 11:43:07
 */
public class AlipayEbppEbppTransferSecondentryCreateModel extends AlipayObject {

	private static final long serialVersionUID = 8426457711369194545L;

	/**
	 * 收单产品编码。进件按产品维度逐个进行：同一商户多个产品须分别调用本接口，每次记录一个产品的进件流水。由邦道侧按实际进件产品选择。
	 */
	@ApiField("acquiring_product")
	private String acquiringProduct;

	/**
	 * 收单费率。单位：百分比数值，以小数文本传输（0.10% 传 0.1000），落库 DECIMAL(10,4)。
	 */
	@ApiField("acquiring_rate")
	private String acquiringRate;

	/**
	 * 进件提交时间，按产品维度分开记录。取自邦道进件系统。时间文本，格式 yyyyMMdd HH:mm:ss，非法日期拒绝。
	 */
	@ApiField("entry_date")
	private Date entryDate;

	/**
	 * 进件成功时间，按产品维度分开记录，格式同 entry_date。取自邦道进件系统。
	 */
	@ApiField("entry_success_date")
	private Date entrySuccessDate;

	/**
	 * 扩展参数
	 */
	@ApiField("ext_info")
	private String extInfo;

	/**
	 * 整体费率（SaaS 综合费率 = 支付费率 + 服务费率）。单位与范围同收单费率（0 ≤ v < 1，小数 4 位内）。
	 */
	@ApiField("overall_rate")
	private String overallRate;

	/**
	 * 直拓物业公司名称，仅物业直拓场景使用的商户主体信息。取自邦道进件系统，≤128 字符。
	 */
	@ApiField("property_name")
	private String propertyName;

	/**
	 * 直拓物业公司 PID，仅直拓场景使用的商户身份标识。取自邦道进件系统，纯数字串 ≤32。
	 */
	@ApiField("property_pid")
	private String propertyPid;

	/**
	 * 调用方流水号，仅用于溯源与回传侧对账
	 */
	@ApiField("request_id")
	private String requestId;

	/**
	 * 业务场景编码，决定场景条件必填规则
	 */
	@ApiField("scene")
	private String scene;

	/**
	 * 二级物业公司名称，商户主体信息。取自邦道进件系统，≤128 字符。
	 */
	@ApiField("secondproperty_name")
	private String secondpropertyName;

	/**
	 * 二级物业公司 PID，商户身份标识。取自邦道进件系统，纯数字串 ≤32。
	 */
	@ApiField("secondproperty_pid")
	private String secondpropertyPid;

	/**
	 * 二级商户 SMID（16 位数字串），商户身份标识，供数仓按 SMID 维度加工。取自邦道进件系统，纯数字串 ≤32。
	 */
	@ApiField("secondproperty_smid")
	private String secondpropertySmid;

	/**
	 * 服务费率，推算值 = 整体费率 - 收单费率
全场景必传，且满足 |overall?acquiring?service| ≤ 0.0001
	 */
	@ApiField("service_rate")
	private String serviceRate;

	/**
	 * 一级平台商（SaaS 平台商）公司名称，商户主体信息，供数仓商户维度归并与费率比对
	 */
	@ApiField("serviceprovide_name")
	private String serviceprovideName;

	/**
	 * 一级平台商支付宝合作者 PID（2088 开头 16 位数字），商户身份标识，供数仓 mif 打标与费率比对。取自邦道进件系统，纯数字串 ≤32。
	 */
	@ApiField("serviceprovide_pid")
	private String serviceprovidePid;

	public String getAcquiringProduct() {
		return this.acquiringProduct;
	}
	public void setAcquiringProduct(String acquiringProduct) {
		this.acquiringProduct = acquiringProduct;
	}

	public String getAcquiringRate() {
		return this.acquiringRate;
	}
	public void setAcquiringRate(String acquiringRate) {
		this.acquiringRate = acquiringRate;
	}

	public Date getEntryDate() {
		return this.entryDate;
	}
	public void setEntryDate(Date entryDate) {
		this.entryDate = entryDate;
	}

	public Date getEntrySuccessDate() {
		return this.entrySuccessDate;
	}
	public void setEntrySuccessDate(Date entrySuccessDate) {
		this.entrySuccessDate = entrySuccessDate;
	}

	public String getExtInfo() {
		return this.extInfo;
	}
	public void setExtInfo(String extInfo) {
		this.extInfo = extInfo;
	}

	public String getOverallRate() {
		return this.overallRate;
	}
	public void setOverallRate(String overallRate) {
		this.overallRate = overallRate;
	}

	public String getPropertyName() {
		return this.propertyName;
	}
	public void setPropertyName(String propertyName) {
		this.propertyName = propertyName;
	}

	public String getPropertyPid() {
		return this.propertyPid;
	}
	public void setPropertyPid(String propertyPid) {
		this.propertyPid = propertyPid;
	}

	public String getRequestId() {
		return this.requestId;
	}
	public void setRequestId(String requestId) {
		this.requestId = requestId;
	}

	public String getScene() {
		return this.scene;
	}
	public void setScene(String scene) {
		this.scene = scene;
	}

	public String getSecondpropertyName() {
		return this.secondpropertyName;
	}
	public void setSecondpropertyName(String secondpropertyName) {
		this.secondpropertyName = secondpropertyName;
	}

	public String getSecondpropertyPid() {
		return this.secondpropertyPid;
	}
	public void setSecondpropertyPid(String secondpropertyPid) {
		this.secondpropertyPid = secondpropertyPid;
	}

	public String getSecondpropertySmid() {
		return this.secondpropertySmid;
	}
	public void setSecondpropertySmid(String secondpropertySmid) {
		this.secondpropertySmid = secondpropertySmid;
	}

	public String getServiceRate() {
		return this.serviceRate;
	}
	public void setServiceRate(String serviceRate) {
		this.serviceRate = serviceRate;
	}

	public String getServiceprovideName() {
		return this.serviceprovideName;
	}
	public void setServiceprovideName(String serviceprovideName) {
		this.serviceprovideName = serviceprovideName;
	}

	public String getServiceprovidePid() {
		return this.serviceprovidePid;
	}
	public void setServiceprovidePid(String serviceprovidePid) {
		this.serviceprovidePid = serviceprovidePid;
	}

}
