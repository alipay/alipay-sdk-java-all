package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 课程删除
 *
 * @author auto create
 * @since 1.0, 2026-12-07 12:53:03
 */
public class AlipayCommerceEducateAcademicCourseDeleteModel extends AlipayObject {

	private static final long serialVersionUID = 5857797178715123917L;

	/**
	 * null
	 */
	@ApiListField("course_codes")
	@ApiField("string")
	private List<String> courseCodes;

	/**
	 * 学校id
	 */
	@ApiField("inst_id")
	private String instId;

	public List<String> getCourseCodes() {
		return this.courseCodes;
	}
	public void setCourseCodes(List<String> courseCodes) {
		this.courseCodes = courseCodes;
	}

	public String getInstId() {
		return this.instId;
	}
	public void setInstId(String instId) {
		this.instId = instId;
	}

}
