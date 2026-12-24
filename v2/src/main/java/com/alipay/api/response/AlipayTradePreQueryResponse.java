package com.alipay.api.response;

import java.util.Date;
import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.trade.pre.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-17 11:13:04
 */
public class AlipayTradePreQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 4152423555541342871L;

	/** 
	 * 买家认证类型
	 */
	@ApiField("buyer_cert_type")
	private String buyerCertType;

	/** 
	 * 买家实名认证时间
	 */
	@ApiField("buyer_pass_certify_time")
	private Date buyerPassCertifyTime;

	/** 
	 * 买家是否绑定国内银行卡
	 */
	@ApiField("is_buyer_bind_domestic_bankcard")
	private String isBuyerBindDomesticBankcard;

	/** 
	 * 买家是否绑定国内手机号
	 */
	@ApiField("is_buyer_bind_domestic_mobile")
	private String isBuyerBindDomesticMobile;

	/** 
	 * 卖家账号类型，1:单位、2:个人。
	 */
	@ApiField("seller_type")
	private String sellerType;

	public void setBuyerCertType(String buyerCertType) {
		this.buyerCertType = buyerCertType;
	}
	public String getBuyerCertType( ) {
		return this.buyerCertType;
	}

	public void setBuyerPassCertifyTime(Date buyerPassCertifyTime) {
		this.buyerPassCertifyTime = buyerPassCertifyTime;
	}
	public Date getBuyerPassCertifyTime( ) {
		return this.buyerPassCertifyTime;
	}

	public void setIsBuyerBindDomesticBankcard(String isBuyerBindDomesticBankcard) {
		this.isBuyerBindDomesticBankcard = isBuyerBindDomesticBankcard;
	}
	public String getIsBuyerBindDomesticBankcard( ) {
		return this.isBuyerBindDomesticBankcard;
	}

	public void setIsBuyerBindDomesticMobile(String isBuyerBindDomesticMobile) {
		this.isBuyerBindDomesticMobile = isBuyerBindDomesticMobile;
	}
	public String getIsBuyerBindDomesticMobile( ) {
		return this.isBuyerBindDomesticMobile;
	}

	public void setSellerType(String sellerType) {
		this.sellerType = sellerType;
	}
	public String getSellerType( ) {
		return this.sellerType;
	}

}
