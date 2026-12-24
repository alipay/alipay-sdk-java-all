package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.educate.academic.teachingclass.create response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-04 18:18:05
 */
public class AlipayCommerceEducateAcademicTeachingclassCreateResponse extends AlipayResponse {

	private static final long serialVersionUID = 7656775566775553249L;

	/** 
	 * 教学班ID
	 */
	@ApiField("teaching_class_id")
	private String teachingClassId;

	public void setTeachingClassId(String teachingClassId) {
		this.teachingClassId = teachingClassId;
	}
	public String getTeachingClassId( ) {
		return this.teachingClassId;
	}

}
