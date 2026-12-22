package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.domain.CrowdMatchStrategyVO;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.user.gameopenpromo.crowdstrategy.match response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-17 11:48:04
 */
public class AlipayUserGameopenpromoCrowdstrategyMatchResponse extends AlipayResponse {

	private static final long serialVersionUID = 2252377378977148316L;

	/** 
	 * true 表示命中了策略；false 表示没有命中策略
	 */
	@ApiField("hit")
	private Boolean hit;

	/** 
	 * 如果hit为true，返回用户命中的策略；hit为false，则返回null
	 */
	@ApiField("strategy")
	private CrowdMatchStrategyVO strategy;

	public void setHit(Boolean hit) {
		this.hit = hit;
	}
	public Boolean getHit( ) {
		return this.hit;
	}

	public void setStrategy(CrowdMatchStrategyVO strategy) {
		this.strategy = strategy;
	}
	public CrowdMatchStrategyVO getStrategy( ) {
		return this.strategy;
	}

}
