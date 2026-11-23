package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 返回参数
 *
 * @author auto create
 * @since 1.0, 2026-11-12 09:53:01
 */
public class JSON extends AlipayObject {

	private static final long serialVersionUID = 6329195513863672832L;

	/**
	 * 数据列表
	 */
	@ApiField("pages")
	private String pages;

	/**
	 * 数据总数
	 */
	@ApiField("total_count")
	private Long totalCount;

	public String getPages() {
		return this.pages;
	}
	public void setPages(String pages) {
		this.pages = pages;
	}

	public Long getTotalCount() {
		return this.totalCount;
	}
	public void setTotalCount(Long totalCount) {
		this.totalCount = totalCount;
	}

}
