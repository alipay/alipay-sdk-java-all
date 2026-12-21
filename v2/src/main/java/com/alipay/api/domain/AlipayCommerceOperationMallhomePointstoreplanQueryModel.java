package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 商综多倍积分门店计划查询
 *
 * @author auto create
 * @since 1.0, 2026-12-11 13:58:01
 */
public class AlipayCommerceOperationMallhomePointstoreplanQueryModel extends AlipayObject {

	private static final long serialVersionUID = 4854415597662752486L;

	/**
	 * 可选，筛选授权商场交集内有待确认、已确认或已驳回状态的计划。
	 */
	@ApiField("confirm_status")
	private String confirmStatus;

	/**
	 * null
	 */
	@ApiListField("mall_ids")
	@ApiField("string")
	private List<String> mallIds;

	/**
	 * 从1开始的页码。
	 */
	@ApiField("page_no")
	private Long pageNo;

	/**
	 * 每页1至100条。
	 */
	@ApiField("page_size")
	private Long pageSize;

	public String getConfirmStatus() {
		return this.confirmStatus;
	}
	public void setConfirmStatus(String confirmStatus) {
		this.confirmStatus = confirmStatus;
	}

	public List<String> getMallIds() {
		return this.mallIds;
	}
	public void setMallIds(List<String> mallIds) {
		this.mallIds = mallIds;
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

}
