package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 通过工号查询职能人员
 *
 * @author auto create
 * @since 1.0, 2026-12-08 16:36:11
 */
public class AlipayBossBaseAntauthorizeOrgrolebyworknoQueryModel extends AlipayObject {

	private static final long serialVersionUID = 1588119466862612432L;

	/**
	 * 通过工号查询职能人员入参
通过工号+兼职账号查询人员部门后，自动赋值nodeCode，复用queryOrgRole向上查找逻辑
	 */
	@ApiField("query")
	private WorkNoOrgRoleQuery query;

	/**
	 * 接口查询信息，包含调用接口的系统、人的域账号、调用类型
	 */
	@ApiField("query_info")
	private QueryInfo queryInfo;

	public WorkNoOrgRoleQuery getQuery() {
		return this.query;
	}
	public void setQuery(WorkNoOrgRoleQuery query) {
		this.query = query;
	}

	public QueryInfo getQueryInfo() {
		return this.queryInfo;
	}
	public void setQueryInfo(QueryInfo queryInfo) {
		this.queryInfo = queryInfo;
	}

}
