package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 操作对象
 *
 * @author auto create
 * @since 1.0, 2026-11-26 10:47:07
 */
public class OperateObject extends AlipayObject {

	private static final long serialVersionUID = 4833746742643511862L;

	/**
	 * 操作对象ID
	 */
	@ApiField("object_id")
	private String objectId;

	/**
	 * 操作对象类型
	 */
	@ApiField("type")
	private String type;

	public String getObjectId() {
		return this.objectId;
	}
	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}

	public String getType() {
		return this.type;
	}
	public void setType(String type) {
		this.type = type;
	}

}
