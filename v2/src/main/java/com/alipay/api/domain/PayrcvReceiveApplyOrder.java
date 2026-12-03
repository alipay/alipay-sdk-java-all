package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 收款申请单查询请求
 *
 * @author auto create
 * @since 1.0, 2026-11-06 14:24:03
 */
public class PayrcvReceiveApplyOrder extends AlipayObject {

	private static final long serialVersionUID = 8457827973325148564L;

	/**
	 * yyyymmdd :   20261028
	 */
	@ApiField("apply_end_date")
	private String applyEndDate;

	/**
	 * 申请单号
	 */
	@ApiField("apply_id")
	private String applyId;

	/**
	 * yyyymmdd：20261028
	 */
	@ApiField("apply_start_date")
	private String applyStartDate;

	/**
	 * ou编码
	 */
	@ApiField("inst_id")
	private String instId;

	/**
	 * 起始页，分页时必须提供
	 */
	@ApiField("page_num")
	private String pageNum;

	/**
	 * 每页显示数，分页时必须提供
	 */
	@ApiField("page_size")
	private String pageSize;

	/**
	 * 收款单申请单类型: advance-预收 receive-应收
	 */
	@ApiField("receive_apply_type_list")
	private String receiveApplyTypeList;

	/**
	 * 销售产品码
	 */
	@ApiField("sales_product_code")
	private String salesProductCode;

	/**
	 * 结算对象pid：当applyId = null时，必填
	 */
	@ApiField("settle_ip_role_id")
	private String settleIpRoleId;

	public String getApplyEndDate() {
		return this.applyEndDate;
	}
	public void setApplyEndDate(String applyEndDate) {
		this.applyEndDate = applyEndDate;
	}

	public String getApplyId() {
		return this.applyId;
	}
	public void setApplyId(String applyId) {
		this.applyId = applyId;
	}

	public String getApplyStartDate() {
		return this.applyStartDate;
	}
	public void setApplyStartDate(String applyStartDate) {
		this.applyStartDate = applyStartDate;
	}

	public String getInstId() {
		return this.instId;
	}
	public void setInstId(String instId) {
		this.instId = instId;
	}

	public String getPageNum() {
		return this.pageNum;
	}
	public void setPageNum(String pageNum) {
		this.pageNum = pageNum;
	}

	public String getPageSize() {
		return this.pageSize;
	}
	public void setPageSize(String pageSize) {
		this.pageSize = pageSize;
	}

	public String getReceiveApplyTypeList() {
		return this.receiveApplyTypeList;
	}
	public void setReceiveApplyTypeList(String receiveApplyTypeList) {
		this.receiveApplyTypeList = receiveApplyTypeList;
	}

	public String getSalesProductCode() {
		return this.salesProductCode;
	}
	public void setSalesProductCode(String salesProductCode) {
		this.salesProductCode = salesProductCode;
	}

	public String getSettleIpRoleId() {
		return this.settleIpRoleId;
	}
	public void setSettleIpRoleId(String settleIpRoleId) {
		this.settleIpRoleId = settleIpRoleId;
	}

}
