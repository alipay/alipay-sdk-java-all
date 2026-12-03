package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;
import com.alipay.api.domain.PlaceInfo;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.educate.roster.dormitory.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-12 14:51:34
 */
public class AlipayCommerceEducateRosterDormitoryQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 4791351514523594192L;

	/** 
	 * null
	 */
	@ApiListField("candidate_place_list")
	@ApiField("place_info")
	private List<PlaceInfo> candidatePlaceList;

	/** 
	 * 宿舍编号
	 */
	@ApiField("current_out_biz_no")
	private String currentOutBizNo;

	/** 
	 * 宿舍楼Id
	 */
	@ApiField("current_parent_place_id")
	private String currentParentPlaceId;

	/** 
	 * 宿舍楼名称
	 */
	@ApiField("current_parent_place_name")
	private String currentParentPlaceName;

	/** 
	 * 宿舍Id
	 */
	@ApiField("current_place_id")
	private String currentPlaceId;

	/** 
	 * 宿舍名称
	 */
	@ApiField("current_place_name")
	private String currentPlaceName;

	/** 
	 * 学号
	 */
	@ApiField("employee_no")
	private String employeeNo;

	/** 
	 * 学生姓名
	 */
	@ApiField("name")
	private String name;

	/** 
	 * 计算机技术2026级
	 */
	@ApiField("node_name")
	private String nodeName;

	public void setCandidatePlaceList(List<PlaceInfo> candidatePlaceList) {
		this.candidatePlaceList = candidatePlaceList;
	}
	public List<PlaceInfo> getCandidatePlaceList( ) {
		return this.candidatePlaceList;
	}

	public void setCurrentOutBizNo(String currentOutBizNo) {
		this.currentOutBizNo = currentOutBizNo;
	}
	public String getCurrentOutBizNo( ) {
		return this.currentOutBizNo;
	}

	public void setCurrentParentPlaceId(String currentParentPlaceId) {
		this.currentParentPlaceId = currentParentPlaceId;
	}
	public String getCurrentParentPlaceId( ) {
		return this.currentParentPlaceId;
	}

	public void setCurrentParentPlaceName(String currentParentPlaceName) {
		this.currentParentPlaceName = currentParentPlaceName;
	}
	public String getCurrentParentPlaceName( ) {
		return this.currentParentPlaceName;
	}

	public void setCurrentPlaceId(String currentPlaceId) {
		this.currentPlaceId = currentPlaceId;
	}
	public String getCurrentPlaceId( ) {
		return this.currentPlaceId;
	}

	public void setCurrentPlaceName(String currentPlaceName) {
		this.currentPlaceName = currentPlaceName;
	}
	public String getCurrentPlaceName( ) {
		return this.currentPlaceName;
	}

	public void setEmployeeNo(String employeeNo) {
		this.employeeNo = employeeNo;
	}
	public String getEmployeeNo( ) {
		return this.employeeNo;
	}

	public void setName(String name) {
		this.name = name;
	}
	public String getName( ) {
		return this.name;
	}

	public void setNodeName(String nodeName) {
		this.nodeName = nodeName;
	}
	public String getNodeName( ) {
		return this.nodeName;
	}

}
