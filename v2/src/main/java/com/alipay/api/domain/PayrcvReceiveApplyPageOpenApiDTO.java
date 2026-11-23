package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 收款申请单分页信息
 *
 * @author auto create
 * @since 1.0, 2026-11-06 14:24:03
 */
public class PayrcvReceiveApplyPageOpenApiDTO extends AlipayObject {

	private static final long serialVersionUID = 4448539485456577695L;

	/**
	 * 当前页数
	 */
	@ApiField("current_page")
	private String currentPage;

	/**
	 * 收款申请单信息openapi
	 */
	@ApiListField("datas")
	@ApiField("payrcv_receive_apply_open_api_d_t_o")
	private List<PayrcvReceiveApplyOpenApiDTO> datas;

	/**
	 * 每页大小
	 */
	@ApiField("page_size")
	private String pageSize;

	/**
	 * 数据总条数
	 */
	@ApiField("total_count")
	private String totalCount;

	public String getCurrentPage() {
		return this.currentPage;
	}
	public void setCurrentPage(String currentPage) {
		this.currentPage = currentPage;
	}

	public List<PayrcvReceiveApplyOpenApiDTO> getDatas() {
		return this.datas;
	}
	public void setDatas(List<PayrcvReceiveApplyOpenApiDTO> datas) {
		this.datas = datas;
	}

	public String getPageSize() {
		return this.pageSize;
	}
	public void setPageSize(String pageSize) {
		this.pageSize = pageSize;
	}

	public String getTotalCount() {
		return this.totalCount;
	}
	public void setTotalCount(String totalCount) {
		this.totalCount = totalCount;
	}

}
