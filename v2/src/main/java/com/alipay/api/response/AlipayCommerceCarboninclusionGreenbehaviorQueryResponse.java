package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;
import com.alipay.api.domain.OpenApiGreenBehaviorItem;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.carboninclusion.greenbehavior.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-11 20:32:58
 */
public class AlipayCommerceCarboninclusionGreenbehaviorQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 8474838385746524581L;

	/** 
	 * null
	 */
	@ApiListField("behavior_list")
	@ApiField("open_api_green_behavior_item")
	private List<OpenApiGreenBehaviorItem> behaviorList;

	/** 
	 * 下一页游标信息
	 */
	@ApiField("next_page_token")
	private String nextPageToken;

	public void setBehaviorList(List<OpenApiGreenBehaviorItem> behaviorList) {
		this.behaviorList = behaviorList;
	}
	public List<OpenApiGreenBehaviorItem> getBehaviorList( ) {
		return this.behaviorList;
	}

	public void setNextPageToken(String nextPageToken) {
		this.nextPageToken = nextPageToken;
	}
	public String getNextPageToken( ) {
		return this.nextPageToken;
	}

}
