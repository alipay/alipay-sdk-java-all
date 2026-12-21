package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 人群策略匹配
 *
 * @author auto create
 * @since 1.0, 2026-12-17 11:42:31
 */
public class AlipayUserGameopenpromoCrowdstrategyMatchModel extends AlipayObject {

	private static final long serialVersionUID = 8783787212277683745L;

	/**
	 * 用于标记支付宝用户在应用下的唯一标识
	 */
	@ApiField("open_id")
	private String openId;

	/**
	 * 场景ID，当前暂时只有SND_CHARGE_LIFT（二充拉升场景）
	 */
	@ApiField("scene_id")
	private String sceneId;

	/**
	 * 支付宝用户的userId。
	 */
	@ApiField("user_id")
	private String userId;

	public String getOpenId() {
		return this.openId;
	}
	public void setOpenId(String openId) {
		this.openId = openId;
	}

	public String getSceneId() {
		return this.sceneId;
	}
	public void setSceneId(String sceneId) {
		this.sceneId = sceneId;
	}

	public String getUserId() {
		return this.userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}

}
