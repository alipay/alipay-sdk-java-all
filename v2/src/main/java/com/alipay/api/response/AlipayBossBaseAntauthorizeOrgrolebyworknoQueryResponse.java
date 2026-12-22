package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.domain.OrgRoleDTO;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.boss.base.antauthorize.orgrolebyworkno.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-08 16:43:05
 */
public class AlipayBossBaseAntauthorizeOrgrolebyworknoQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 4491642484461229166L;

	/** 
	 * 组织节点上人员信息
	 */
	@ApiField("org_role")
	private OrgRoleDTO orgRole;

	public void setOrgRole(OrgRoleDTO orgRole) {
		this.orgRole = orgRole;
	}
	public OrgRoleDTO getOrgRole( ) {
		return this.orgRole;
	}

}
