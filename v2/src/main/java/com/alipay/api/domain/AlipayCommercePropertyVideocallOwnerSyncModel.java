package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 小区业主白名单同步接口
 *
 * @author auto create
 * @since 1.0, 2026-10-29 10:48:01
 */
public class AlipayCommercePropertyVideocallOwnerSyncModel extends AlipayObject {

	private static final long serialVersionUID = 5596978918772277545L;

	/**
	 * null
	 */
	@ApiListField("user_list")
	@ApiField("owner_white_v_o")
	private List<OwnerWhiteVO> userList;

	public List<OwnerWhiteVO> getUserList() {
		return this.userList;
	}
	public void setUserList(List<OwnerWhiteVO> userList) {
		this.userList = userList;
	}

}
