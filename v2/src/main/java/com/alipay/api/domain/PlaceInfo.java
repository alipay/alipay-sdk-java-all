package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-11-12 14:51:34
 */
public class PlaceInfo extends AlipayObject {

	private static final long serialVersionUID = 4838759968571936313L;

	/**
	 * 学校id
	 */
	@ApiField("inst_id")
	private String instId;

	/**
	 * 地点编码
	 */
	@ApiField("out_biz_no")
	private String outBizNo;

	/**
	 * 父地点编码-宿舍楼编码
	 */
	@ApiField("parent_out_biz_no")
	private String parentOutBizNo;

	/**
	 * 父地点id-宿舍楼
	 */
	@ApiField("parent_place_id")
	private String parentPlaceId;

	/**
	 * 父地点名称
	 */
	@ApiField("parent_place_name")
	private String parentPlaceName;

	/**
	 * 地点唯一id
	 */
	@ApiField("place_id")
	private String placeId;

	/**
	 * 地点名称-宿舍名称
	 */
	@ApiField("place_name")
	private String placeName;

	public String getInstId() {
		return this.instId;
	}
	public void setInstId(String instId) {
		this.instId = instId;
	}

	public String getOutBizNo() {
		return this.outBizNo;
	}
	public void setOutBizNo(String outBizNo) {
		this.outBizNo = outBizNo;
	}

	public String getParentOutBizNo() {
		return this.parentOutBizNo;
	}
	public void setParentOutBizNo(String parentOutBizNo) {
		this.parentOutBizNo = parentOutBizNo;
	}

	public String getParentPlaceId() {
		return this.parentPlaceId;
	}
	public void setParentPlaceId(String parentPlaceId) {
		this.parentPlaceId = parentPlaceId;
	}

	public String getParentPlaceName() {
		return this.parentPlaceName;
	}
	public void setParentPlaceName(String parentPlaceName) {
		this.parentPlaceName = parentPlaceName;
	}

	public String getPlaceId() {
		return this.placeId;
	}
	public void setPlaceId(String placeId) {
		this.placeId = placeId;
	}

	public String getPlaceName() {
		return this.placeName;
	}
	public void setPlaceName(String placeName) {
		this.placeName = placeName;
	}

}
