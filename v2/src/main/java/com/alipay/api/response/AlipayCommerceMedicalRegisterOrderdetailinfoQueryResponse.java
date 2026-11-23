package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.domain.RegisterPatientDetailInfo;
import com.alipay.api.domain.MedicalRegisterOrderInfo;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.medical.register.orderdetailinfo.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-20 18:44:51
 */
public class AlipayCommerceMedicalRegisterOrderdetailinfoQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 1592596768229415551L;

	/** 
	 * 按钮提示文案
	 */
	@ApiField("button_gray_tips")
	private String buttonGrayTips;

	/** 
	 * 支付取号按钮展示状态，不表示接口调用结果；为空或未返回时不展示该按钮。
	 */
	@ApiField("button_status")
	private String buttonStatus;

	/** 
	 * 就诊人信息
	 */
	@ApiField("patient_info")
	private RegisterPatientDetailInfo patientInfo;

	/** 
	 * 就诊信息
	 */
	@ApiField("register_info")
	private MedicalRegisterOrderInfo registerInfo;

	/** 
	 * scm埋点
	 */
	@ApiField("scm_info")
	private String scmInfo;

	public void setButtonGrayTips(String buttonGrayTips) {
		this.buttonGrayTips = buttonGrayTips;
	}
	public String getButtonGrayTips( ) {
		return this.buttonGrayTips;
	}

	public void setButtonStatus(String buttonStatus) {
		this.buttonStatus = buttonStatus;
	}
	public String getButtonStatus( ) {
		return this.buttonStatus;
	}

	public void setPatientInfo(RegisterPatientDetailInfo patientInfo) {
		this.patientInfo = patientInfo;
	}
	public RegisterPatientDetailInfo getPatientInfo( ) {
		return this.patientInfo;
	}

	public void setRegisterInfo(MedicalRegisterOrderInfo registerInfo) {
		this.registerInfo = registerInfo;
	}
	public MedicalRegisterOrderInfo getRegisterInfo( ) {
		return this.registerInfo;
	}

	public void setScmInfo(String scmInfo) {
		this.scmInfo = scmInfo;
	}
	public String getScmInfo( ) {
		return this.scmInfo;
	}

}
