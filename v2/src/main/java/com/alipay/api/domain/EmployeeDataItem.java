package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-11-25 21:20:20
 */
public class EmployeeDataItem extends AlipayObject {

	private static final long serialVersionUID = 6289523397187764558L;

	/**
	 * null
	 */
	@ApiListField("fields")
	@ApiField("field_list")
	private List<FieldList> fields;

	public List<FieldList> getFields() {
		return this.fields;
	}
	public void setFields(List<FieldList> fields) {
		this.fields = fields;
	}

}
