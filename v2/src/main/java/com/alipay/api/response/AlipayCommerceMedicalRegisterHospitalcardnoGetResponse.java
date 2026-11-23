package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.medical.register.hospitalcardno.get response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-16 15:17:59
 */
public class AlipayCommerceMedicalRegisterHospitalcardnoGetResponse extends AlipayResponse {

	private static final long serialVersionUID = 3836142965759574527L;

	/** 
	 * 医院就诊卡号
	 */
	@ApiField("card_no")
	private String cardNo;

	/** 
	 * "如何获取"跳转链接
	 */
	@ApiField("how_to_get_url")
	private String howToGetUrl;

	/** 
	 * 主标题（如：北京协和医院患者 ID）
	 */
	@ApiField("main_title")
	private String mainTitle;

	/** 
	 * 医院就诊卡号查询返回属性
	 */
	@ApiField("res_prop")
	private String resProp;

	/** 
	 * 是否展示卡号填写（true: 需要填写）
	 */
	@ApiField("show_card_flag")
	private Boolean showCardFlag;

	/** 
	 * 副标题（如：请填写真实就诊卡号，否则加号会不通过）
	 */
	@ApiField("sub_title")
	private String subTitle;

	public void setCardNo(String cardNo) {
		this.cardNo = cardNo;
	}
	public String getCardNo( ) {
		return this.cardNo;
	}

	public void setHowToGetUrl(String howToGetUrl) {
		this.howToGetUrl = howToGetUrl;
	}
	public String getHowToGetUrl( ) {
		return this.howToGetUrl;
	}

	public void setMainTitle(String mainTitle) {
		this.mainTitle = mainTitle;
	}
	public String getMainTitle( ) {
		return this.mainTitle;
	}

	public void setResProp(String resProp) {
		this.resProp = resProp;
	}
	public String getResProp( ) {
		return this.resProp;
	}

	public void setShowCardFlag(Boolean showCardFlag) {
		this.showCardFlag = showCardFlag;
	}
	public Boolean getShowCardFlag( ) {
		return this.showCardFlag;
	}

	public void setSubTitle(String subTitle) {
		this.subTitle = subTitle;
	}
	public String getSubTitle( ) {
		return this.subTitle;
	}

}
