package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 成品油库存规则查询
 *
 * @author auto create
 * @since 1.0, 2026-11-16 13:37:03
 */
public class AlipayCommerceEcIndustryinvoiceOilconfigQueryModel extends AlipayObject {

	private static final long serialVersionUID = 7742522356945862748L;

	/**
	 * 19位完整成品油税收分类编码；不筛选时不传该字段，不要传空字符串。
	 */
	@ApiField("item_tax_code")
	private String itemTaxCode;

	/**
	 * 页码，从1开始；不传时默认为1。
	 */
	@ApiField("page_num")
	private Long pageNum;

	/**
	 * 每页条数，取值1至100的整数；不传时默认为10。
	 */
	@ApiField("page_size")
	private Long pageSize;

	/**
	 * 已授权企业的纳税人识别号，须与网关授权商户对应
	 */
	@ApiField("tax_no")
	private String taxNo;

	public String getItemTaxCode() {
		return this.itemTaxCode;
	}
	public void setItemTaxCode(String itemTaxCode) {
		this.itemTaxCode = itemTaxCode;
	}

	public Long getPageNum() {
		return this.pageNum;
	}
	public void setPageNum(Long pageNum) {
		this.pageNum = pageNum;
	}

	public Long getPageSize() {
		return this.pageSize;
	}
	public void setPageSize(Long pageSize) {
		this.pageSize = pageSize;
	}

	public String getTaxNo() {
		return this.taxNo;
	}
	public void setTaxNo(String taxNo) {
		this.taxNo = taxNo;
	}

}
