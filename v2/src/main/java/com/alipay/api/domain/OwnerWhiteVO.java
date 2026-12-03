package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-10-29 10:48:01
 */
public class OwnerWhiteVO extends AlipayObject {

	private static final long serialVersionUID = 4863216184294318323L;

	/**
	 * Y:删除
	 */
	@ApiField("delete_flag")
	private String deleteFlag;

	/**
	 * 业主id
	 */
	@ApiField("owner_id")
	private String ownerId;

	public String getDeleteFlag() {
		return this.deleteFlag;
	}
	public void setDeleteFlag(String deleteFlag) {
		this.deleteFlag = deleteFlag;
	}

	public String getOwnerId() {
		return this.ownerId;
	}
	public void setOwnerId(String ownerId) {
		this.ownerId = ownerId;
	}

}
