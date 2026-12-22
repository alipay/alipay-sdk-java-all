package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;
import com.alipay.api.domain.AcademicCourse;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.educate.academic.course.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-07 13:53:03
 */
public class AlipayCommerceEducateAcademicCourseQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 4338859187529414844L;

	/** 
	 * null
	 */
	@ApiListField("items")
	@ApiField("academic_course")
	private List<AcademicCourse> items;

	/** 
	 * 总条数
	 */
	@ApiField("total")
	private String total;

	public void setItems(List<AcademicCourse> items) {
		this.items = items;
	}
	public List<AcademicCourse> getItems( ) {
		return this.items;
	}

	public void setTotal(String total) {
		this.total = total;
	}
	public String getTotal( ) {
		return this.total;
	}

}
