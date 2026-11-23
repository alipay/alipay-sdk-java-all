package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 查询好大夫用户绑定的域内用户
 *
 * @author auto create
 * @since 1.0, 2026-11-04 14:32:57
 */
public class AlipayCommerceMedicalServiceuserUserQueryModel extends AlipayObject {

	private static final long serialVersionUID = 4321939829962941172L;

	/**
	 * null
	 */
	@ApiListField("hdf_user_list")
	@ApiField("string")
	private List<String> hdfUserList;

	public List<String> getHdfUserList() {
		return this.hdfUserList;
	}
	public void setHdfUserList(List<String> hdfUserList) {
		this.hdfUserList = hdfUserList;
	}

}
