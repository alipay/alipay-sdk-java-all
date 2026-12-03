package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 学生和宿舍信息查询
 *
 * @author auto create
 * @since 1.0, 2026-11-12 14:51:34
 */
public class AlipayCommerceEducateRosterDormitoryQueryModel extends AlipayObject {

	private static final long serialVersionUID = 8538351587665592865L;

	/**
	 * 学号
	 */
	@ApiField("employee_no")
	private String employeeNo;

	/**
	 * 学校ID
	 */
	@ApiField("inst_id")
	private String instId;

	/**
	 * 用户支付宝openid
	 */
	@ApiField("open_id")
	private String openId;

	/**
	 * 页号
	 */
	@ApiField("page_num")
	private String pageNum;

	/**
	 * 页大小
	 */
	@ApiField("page_size")
	private String pageSize;

	/**
	 * 宿舍名称
	 */
	@ApiField("place_name")
	private String placeName;

	/**
	 * 用户支付宝uid
	 */
	@ApiField("uid")
	private String uid;

	public String getEmployeeNo() {
		return this.employeeNo;
	}
	public void setEmployeeNo(String employeeNo) {
		this.employeeNo = employeeNo;
	}

	public String getInstId() {
		return this.instId;
	}
	public void setInstId(String instId) {
		this.instId = instId;
	}

	public String getOpenId() {
		return this.openId;
	}
	public void setOpenId(String openId) {
		this.openId = openId;
	}

	public String getPageNum() {
		return this.pageNum;
	}
	public void setPageNum(String pageNum) {
		this.pageNum = pageNum;
	}

	public String getPageSize() {
		return this.pageSize;
	}
	public void setPageSize(String pageSize) {
		this.pageSize = pageSize;
	}

	public String getPlaceName() {
		return this.placeName;
	}
	public void setPlaceName(String placeName) {
		this.placeName = placeName;
	}

	public String getUid() {
		return this.uid;
	}
	public void setUid(String uid) {
		this.uid = uid;
	}

}
