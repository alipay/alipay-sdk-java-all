package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.domain.OperateLogDetailResponse;
import com.alipay.api.domain.PageResInfo;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.data.dataservice.ad.operatelog.batchquery response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-03 09:58:01
 */
public class AlipayDataDataserviceAdOperatelogBatchqueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 6194592225435654875L;

	/** 
	 * 操作记录详情列表
	 */
	@ApiField("list")
	private OperateLogDetailResponse list;

	/** 
	 * 分页信息
	 */
	@ApiField("pagination")
	private PageResInfo pagination;

	public void setList(OperateLogDetailResponse list) {
		this.list = list;
	}
	public OperateLogDetailResponse getList( ) {
		return this.list;
	}

	public void setPagination(PageResInfo pagination) {
		this.pagination = pagination;
	}
	public PageResInfo getPagination( ) {
		return this.pagination;
	}

}
