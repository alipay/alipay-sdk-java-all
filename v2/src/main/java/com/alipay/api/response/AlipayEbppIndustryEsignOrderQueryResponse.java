package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.ebpp.industry.esign.order.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-09 12:13:02
 */
public class AlipayEbppIndustryEsignOrderQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 3561236658726243897L;

	/** 
	 * 电子签服务商在晓叶开放平台定义的能力编码
	 */
	@ApiField("ability_code")
	private String abilityCode;

	/** 
	 * 处理完成时间，精确到秒
	 */
	@ApiField("completed_time")
	private String completedTime;

	/** 
	 * 晓叶商户企业编码
	 */
	@ApiField("enterprise_no")
	private String enterpriseNo;

	/** 
	 * 核销金额，单位元，当指定核销金额的产品会携带该参数
	 */
	@ApiField("estimated_price")
	private String estimatedPrice;

	/** 
	 * 晓叶核销单号
	 */
	@ApiField("order_no")
	private String orderNo;

	/** 
	 * 商户单据号
	 */
	@ApiField("out_biz_no")
	private String outBizNo;

	/** 
	 * 电子签服务商在晓叶开放平台定义的产品编号
	 */
	@ApiField("product_no")
	private String productNo;

	/** 
	 * 单据核销状态
（核销中：PROCESSING；核销成功SUCCESS；核销失败：FAILED）
	 */
	@ApiField("status")
	private String status;

	/** 
	 * 能力使用时间，精确到秒
	 */
	@ApiField("use_time")
	private String useTime;

	public void setAbilityCode(String abilityCode) {
		this.abilityCode = abilityCode;
	}
	public String getAbilityCode( ) {
		return this.abilityCode;
	}

	public void setCompletedTime(String completedTime) {
		this.completedTime = completedTime;
	}
	public String getCompletedTime( ) {
		return this.completedTime;
	}

	public void setEnterpriseNo(String enterpriseNo) {
		this.enterpriseNo = enterpriseNo;
	}
	public String getEnterpriseNo( ) {
		return this.enterpriseNo;
	}

	public void setEstimatedPrice(String estimatedPrice) {
		this.estimatedPrice = estimatedPrice;
	}
	public String getEstimatedPrice( ) {
		return this.estimatedPrice;
	}

	public void setOrderNo(String orderNo) {
		this.orderNo = orderNo;
	}
	public String getOrderNo( ) {
		return this.orderNo;
	}

	public void setOutBizNo(String outBizNo) {
		this.outBizNo = outBizNo;
	}
	public String getOutBizNo( ) {
		return this.outBizNo;
	}

	public void setProductNo(String productNo) {
		this.productNo = productNo;
	}
	public String getProductNo( ) {
		return this.productNo;
	}

	public void setStatus(String status) {
		this.status = status;
	}
	public String getStatus( ) {
		return this.status;
	}

	public void setUseTime(String useTime) {
		this.useTime = useTime;
	}
	public String getUseTime( ) {
		return this.useTime;
	}

}
