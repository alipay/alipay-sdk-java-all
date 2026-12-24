package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 教学班删除
 *
 * @author auto create
 * @since 1.0, 2026-12-07 12:53:03
 */
public class AlipayCommerceEducateAcademicTeachingclassDeleteModel extends AlipayObject {

	private static final long serialVersionUID = 5316142581939572423L;

	/**
	 * 班号
	 */
	@ApiField("class_no")
	private String classNo;

	/**
	 * 学校ID
	 */
	@ApiField("inst_id")
	private String instId;

	public String getClassNo() {
		return this.classNo;
	}
	public void setClassNo(String classNo) {
		this.classNo = classNo;
	}

	public String getInstId() {
		return this.instId;
	}
	public void setInstId(String instId) {
		this.instId = instId;
	}

}
