package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 两轮充电桩数据点位输出
 *
 * @author auto create
 * @since 1.0, 2026-11-26 15:27:59
 */
public class AlipayCommerceTransportEbikeChargestationsPullModel extends AlipayObject {

	private static final long serialVersionUID = 4437238694365591886L;

	/**
	 * 充电桩数据归属的服务品牌商，联系支付宝侧获取
	 */
	@ApiField("brand_code")
	private String brandCode;

	/**
	 * 城市编码,高德标准
	 */
	@ApiField("city_code")
	private String cityCode;

	/**
	 * 用于下一页查询的游标，从上一页查询结果中获取。第一页查询不需要传入，第二页开始必须要传入
	 */
	@ApiField("cursor")
	private String cursor;

	/**
	 * 当前页码
	 */
	@ApiField("page_no")
	private Long pageNo;

	/**
	 * 分页大小
	 */
	@ApiField("page_size")
	private Long pageSize;

	/**
	 * 合作方编码，由支付宝侧分配
	 */
	@ApiField("partner_code")
	private String partnerCode;

	public String getBrandCode() {
		return this.brandCode;
	}
	public void setBrandCode(String brandCode) {
		this.brandCode = brandCode;
	}

	public String getCityCode() {
		return this.cityCode;
	}
	public void setCityCode(String cityCode) {
		this.cityCode = cityCode;
	}

	public String getCursor() {
		return this.cursor;
	}
	public void setCursor(String cursor) {
		this.cursor = cursor;
	}

	public Long getPageNo() {
		return this.pageNo;
	}
	public void setPageNo(Long pageNo) {
		this.pageNo = pageNo;
	}

	public Long getPageSize() {
		return this.pageSize;
	}
	public void setPageSize(Long pageSize) {
		this.pageSize = pageSize;
	}

	public String getPartnerCode() {
		return this.partnerCode;
	}
	public void setPartnerCode(String partnerCode) {
		this.partnerCode = partnerCode;
	}

}
