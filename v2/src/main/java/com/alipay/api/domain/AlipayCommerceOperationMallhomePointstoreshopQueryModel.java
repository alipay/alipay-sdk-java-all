package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 商综多倍积分计划门店查询
 *
 * @author auto create
 * @since 1.0, 2026-12-11 13:55:33
 */
public class AlipayCommerceOperationMallhomePointstoreshopQueryModel extends AlipayObject {

	private static final long serialVersionUID = 3722193643331738955L;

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

	/**
	 * 计划查询接口返回的计划ID。
	 */
	@ApiField("scheme_id")
	private String schemeId;

	/**
	 * 计划当前提交批次；重提后旧批次不可读取。
	 */
	@ApiField("submission_id")
	private String submissionId;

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

	public String getSchemeId() {
		return this.schemeId;
	}
	public void setSchemeId(String schemeId) {
		this.schemeId = schemeId;
	}

	public String getSubmissionId() {
		return this.submissionId;
	}
	public void setSubmissionId(String submissionId) {
		this.submissionId = submissionId;
	}

}
