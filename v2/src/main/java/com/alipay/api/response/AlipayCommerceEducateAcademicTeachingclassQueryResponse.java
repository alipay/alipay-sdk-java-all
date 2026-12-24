package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;
import com.alipay.api.domain.AcademicTeachingClassInfo;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.educate.academic.teachingclass.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-04 18:23:00
 */
public class AlipayCommerceEducateAcademicTeachingclassQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 3422541231916651945L;

	/** 
	 * null
	 */
	@ApiListField("teaching_class_list")
	@ApiField("academic_teaching_class_info")
	private List<AcademicTeachingClassInfo> teachingClassList;

	/** 
	 * 总条数
	 */
	@ApiField("total")
	private String total;

	public void setTeachingClassList(List<AcademicTeachingClassInfo> teachingClassList) {
		this.teachingClassList = teachingClassList;
	}
	public List<AcademicTeachingClassInfo> getTeachingClassList( ) {
		return this.teachingClassList;
	}

	public void setTotal(String total) {
		this.total = total;
	}
	public String getTotal( ) {
		return this.total;
	}

}
