package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 数据明细
 *
 * @author auto create
 * @since 1.0, 2026-12-11 14:43:02
 */
public class DataProductCrRankInfo extends AlipayObject {

	private static final long serialVersionUID = 1658886117582513376L;

	/**
	 * CR等级编号，焕新版取值1-12（1-3=差, 4=较差, 5=中等偏下, 6=中等, 7=较好, 8-12=好）
	 */
	@ApiField("cr_rank")
	private String crRank;

	/**
	 * CR等级描述【差、较差、中等偏下、中等、较好、好】
	 */
	@ApiField("cr_rank_title")
	private String crRankTitle;

	public String getCrRank() {
		return this.crRank;
	}
	public void setCrRank(String crRank) {
		this.crRank = crRank;
	}

	public String getCrRankTitle() {
		return this.crRankTitle;
	}
	public void setCrRankTitle(String crRankTitle) {
		this.crRankTitle = crRankTitle;
	}

}
