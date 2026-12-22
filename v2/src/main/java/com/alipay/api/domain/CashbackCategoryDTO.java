package com.alipay.api.domain;

import java.util.Date;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-12-09 17:03:02
 */
public class CashbackCategoryDTO extends AlipayObject {

	private static final long serialVersionUID = 7822492412276842657L;

	/**
	 * 运营类目编码
	 */
	@ApiField("category_code")
	private String categoryCode;

	/**
	 * 运营类目名称
	 */
	@ApiField("category_name")
	private String categoryName;

	/**
	 * 运营类目类型
	 */
	@ApiField("category_type")
	private String categoryType;

	/**
	 * 创建时间
	 */
	@ApiField("gmt_create")
	private Date gmtCreate;

	/**
	 * 修改时间
	 */
	@ApiField("gmt_modified")
	private Date gmtModified;

	/**
	 * 类目展示排序值，升序排列，数值越小越靠前。触享拉取字典后按此值决定类目展示顺序。
	 */
	@ApiField("sort_no")
	private String sortNo;

	/**
	 * 数据状态
	 */
	@ApiField("status")
	private String status;

	public String getCategoryCode() {
		return this.categoryCode;
	}
	public void setCategoryCode(String categoryCode) {
		this.categoryCode = categoryCode;
	}

	public String getCategoryName() {
		return this.categoryName;
	}
	public void setCategoryName(String categoryName) {
		this.categoryName = categoryName;
	}

	public String getCategoryType() {
		return this.categoryType;
	}
	public void setCategoryType(String categoryType) {
		this.categoryType = categoryType;
	}

	public Date getGmtCreate() {
		return this.gmtCreate;
	}
	public void setGmtCreate(Date gmtCreate) {
		this.gmtCreate = gmtCreate;
	}

	public Date getGmtModified() {
		return this.gmtModified;
	}
	public void setGmtModified(Date gmtModified) {
		this.gmtModified = gmtModified;
	}

	public String getSortNo() {
		return this.sortNo;
	}
	public void setSortNo(String sortNo) {
		this.sortNo = sortNo;
	}

	public String getStatus() {
		return this.status;
	}
	public void setStatus(String status) {
		this.status = status;
	}

}
