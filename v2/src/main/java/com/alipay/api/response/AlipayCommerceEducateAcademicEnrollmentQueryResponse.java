package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;
import com.alipay.api.domain.AcademicEnrollmentStudentInfo;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.educate.academic.enrollment.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-07 11:28:01
 */
public class AlipayCommerceEducateAcademicEnrollmentQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 3881229562353428511L;

	/** 
	 * null
	 */
	@ApiListField("student_list")
	@ApiField("academic_enrollment_student_info")
	private List<AcademicEnrollmentStudentInfo> studentList;

	/** 
	 * 总学生数量
	 */
	@ApiField("total")
	private String total;

	public void setStudentList(List<AcademicEnrollmentStudentInfo> studentList) {
		this.studentList = studentList;
	}
	public List<AcademicEnrollmentStudentInfo> getStudentList( ) {
		return this.studentList;
	}

	public void setTotal(String total) {
		this.total = total;
	}
	public String getTotal( ) {
		return this.total;
	}

}
