package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 充值金资产优惠咨询
 *
 * @author auto create
 * @since 1.0, 2026-11-12 15:02:01
 */
public class AlipayCommerceAcommunicationPointConsultModel extends AlipayObject {

	private static final long serialVersionUID = 4677943525941896545L;

	/**
	 * 订单金额
	 */
	@ApiField("amount")
	private String amount;

	/**
	 * 用户ID
	 */
	@ApiField("open_id")
	private String openId;

	/**
	 * 玩法场景键（promoRule 内层 key，由高阳按通兑侧玩法配置约定传入
	 */
	@ApiField("promo_scene")
	private String promoScene;

	/**
	 * 玩法场景值（promoRule 内层 value，如 top_up_home），与 promo_scene_key
	 */
	@ApiField("promo_scene_key")
	private String promoSceneKey;

	/**
	 * 场景码
	 */
	@ApiField("scene_code")
	private String sceneCode;

	/**
	 * 用户ID
	 */
	@ApiField("user_id")
	private String userId;

	public String getAmount() {
		return this.amount;
	}
	public void setAmount(String amount) {
		this.amount = amount;
	}

	public String getOpenId() {
		return this.openId;
	}
	public void setOpenId(String openId) {
		this.openId = openId;
	}

	public String getPromoScene() {
		return this.promoScene;
	}
	public void setPromoScene(String promoScene) {
		this.promoScene = promoScene;
	}

	public String getPromoSceneKey() {
		return this.promoSceneKey;
	}
	public void setPromoSceneKey(String promoSceneKey) {
		this.promoSceneKey = promoSceneKey;
	}

	public String getSceneCode() {
		return this.sceneCode;
	}
	public void setSceneCode(String sceneCode) {
		this.sceneCode = sceneCode;
	}

	public String getUserId() {
		return this.userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}

}
