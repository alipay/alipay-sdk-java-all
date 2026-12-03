package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 渠道运营展示数据新增is_fee_free和installment_fee_ratio
 *
 * @author auto create
 * @since 1.0, 2026-11-30 16:50:19
 */
public class PrePayOperationInfoViewData extends AlipayObject {

	private static final long serialVersionUID = 8388582652218476186L;

	/**
	 * 分期折扣
	 */
	@ApiField("installment_fee_ratio")
	private String installmentFeeRatio;

	/**
	 * 是否免息
	 */
	@ApiField("is_fee_free")
	private String isFeeFree;

	/**
	 * 渠道或者优惠的图像表达url
	 */
	@ApiField("logo")
	private String logo;

	/**
	 * 卡类型
	 */
	@ApiField("operation_bankcard_type")
	private String operationBankcardType;

	/**
	 * 营销出资主体
建议operation_tip和operation_desc两个字段同时解析做拼接
	 */
	@ApiField("operation_desc")
	private String operationDesc;

	/**
	 * 间连场景下为运营商提供完整营销文案
	 */
	@ApiField("operation_display")
	private String operationDisplay;

	/**
	 * 卡机构id
	 */
	@ApiField("operation_inst_id")
	private String operationInstId;

	/**
	 * 营销文案描述
	 */
	@ApiField("operation_tip")
	private String operationTip;

	/**
	 * 运营信息:支付回传提升体验一致
	 */
	@ApiField("pay_operation_info")
	private String payOperationInfo;

	/**
	 * 运营活动定价
	 */
	@ApiField("promo_price")
	private String promoPrice;

	/**
	 * 营销类型
	 */
	@ApiField("promo_type")
	private String promoType;

	/**
	 * 运营活动门槛信息
	 */
	@ApiField("threshold_amount")
	private String thresholdAmount;

	public String getInstallmentFeeRatio() {
		return this.installmentFeeRatio;
	}
	public void setInstallmentFeeRatio(String installmentFeeRatio) {
		this.installmentFeeRatio = installmentFeeRatio;
	}

	public String getIsFeeFree() {
		return this.isFeeFree;
	}
	public void setIsFeeFree(String isFeeFree) {
		this.isFeeFree = isFeeFree;
	}

	public String getLogo() {
		return this.logo;
	}
	public void setLogo(String logo) {
		this.logo = logo;
	}

	public String getOperationBankcardType() {
		return this.operationBankcardType;
	}
	public void setOperationBankcardType(String operationBankcardType) {
		this.operationBankcardType = operationBankcardType;
	}

	public String getOperationDesc() {
		return this.operationDesc;
	}
	public void setOperationDesc(String operationDesc) {
		this.operationDesc = operationDesc;
	}

	public String getOperationDisplay() {
		return this.operationDisplay;
	}
	public void setOperationDisplay(String operationDisplay) {
		this.operationDisplay = operationDisplay;
	}

	public String getOperationInstId() {
		return this.operationInstId;
	}
	public void setOperationInstId(String operationInstId) {
		this.operationInstId = operationInstId;
	}

	public String getOperationTip() {
		return this.operationTip;
	}
	public void setOperationTip(String operationTip) {
		this.operationTip = operationTip;
	}

	public String getPayOperationInfo() {
		return this.payOperationInfo;
	}
	public void setPayOperationInfo(String payOperationInfo) {
		this.payOperationInfo = payOperationInfo;
	}

	public String getPromoPrice() {
		return this.promoPrice;
	}
	public void setPromoPrice(String promoPrice) {
		this.promoPrice = promoPrice;
	}

	public String getPromoType() {
		return this.promoType;
	}
	public void setPromoType(String promoType) {
		this.promoType = promoType;
	}

	public String getThresholdAmount() {
		return this.thresholdAmount;
	}
	public void setThresholdAmount(String thresholdAmount) {
		this.thresholdAmount = thresholdAmount;
	}

}
