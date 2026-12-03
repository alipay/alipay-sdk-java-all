package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-11-04 14:32:57
 */
public class UserRef extends AlipayObject {

	private static final long serialVersionUID = 3557186463622764637L;

	/**
	 * 好大夫用户id
	 */
	@ApiField("hdf_user")
	private String hdfUser;

	/**
	 * 2090用户
	 */
	@ApiField("health_user")
	private String healthUser;

	public String getHdfUser() {
		return this.hdfUser;
	}
	public void setHdfUser(String hdfUser) {
		this.hdfUser = hdfUser;
	}

	public String getHealthUser() {
		return this.healthUser;
	}
	public void setHealthUser(String healthUser) {
		this.healthUser = healthUser;
	}

}
