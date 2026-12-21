package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 企业业务订正变更明细，描述一次字段变更的对象、字段及变更前后值。
 *
 * @author auto create
 * @since 1.0, 2026-12-11 14:16:40
 */
public class EnterpriseCorrectionChangeDTO extends AlipayObject {

	private static final long serialVersionUID = 1775373978428573993L;

	/**
	 * 变更后的值，新值为空时可省略。
	 */
	@ApiField("after")
	private String after;

	/**
	 * 变更前的值，原值为空时可省略。
	 */
	@ApiField("before")
	private String before;

	/**
	 * 本次变更涉及的业务字段名称。
	 */
	@ApiField("field")
	private String field;

	/**
	 * 变更对象对应的业务数据行标识。
	 */
	@ApiField("row_id")
	private String rowId;

	/**
	 * 变更对象所属业务表。
	 */
	@ApiField("table_name")
	private String tableName;

	public String getAfter() {
		return this.after;
	}
	public void setAfter(String after) {
		this.after = after;
	}

	public String getBefore() {
		return this.before;
	}
	public void setBefore(String before) {
		this.before = before;
	}

	public String getField() {
		return this.field;
	}
	public void setField(String field) {
		this.field = field;
	}

	public String getRowId() {
		return this.rowId;
	}
	public void setRowId(String rowId) {
		this.rowId = rowId;
	}

	public String getTableName() {
		return this.tableName;
	}
	public void setTableName(String tableName) {
		this.tableName = tableName;
	}

}
