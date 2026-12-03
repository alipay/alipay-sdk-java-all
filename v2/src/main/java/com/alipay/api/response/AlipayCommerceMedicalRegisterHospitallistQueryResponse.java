package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;
import com.alipay.api.domain.RegisterHospitalInfoDTO;
import com.alipay.api.domain.RegisterIsvDisplayVO;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.medical.register.hospitallist.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-18 15:17:57
 */
public class AlipayCommerceMedicalRegisterHospitallistQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 6719572252665129466L;

	/** 
	 * 会话id
	 */
	@ApiField("chat_id")
	private String chatId;

	/** 
	 * 是否还有更多数据
	 */
	@ApiField("has_more")
	private Boolean hasMore;

	/** 
	 * null
	 */
	@ApiListField("hospital_list")
	@ApiField("register_hospital_info_d_t_o")
	private List<RegisterHospitalInfoDTO> hospitalList;

	/** 
	 * isv展示信息
	 */
	@ApiField("isv_display")
	private RegisterIsvDisplayVO isvDisplay;

	/** 
	 * 分页key
	 */
	@ApiField("page_key")
	private String pageKey;

	/** 
	 * 可挂号医院列表查询返回属性
	 */
	@ApiField("res_prop")
	private String resProp;

	/** 
	 * 二级缓存key
	 */
	@ApiField("second_page_key")
	private String secondPageKey;

	/** 
	 * 排序类型
	 */
	@ApiField("sort_type")
	private String sortType;

	/** 
	 * 总条数
	 */
	@ApiField("total_count")
	private Long totalCount;

	/** 
	 * 类型，枚举值 LOCAL_HOSPITAL：本地医院 NON_HOSPITAL：其他城市医院
	 */
	@ApiField("type")
	private String type;

	public void setChatId(String chatId) {
		this.chatId = chatId;
	}
	public String getChatId( ) {
		return this.chatId;
	}

	public void setHasMore(Boolean hasMore) {
		this.hasMore = hasMore;
	}
	public Boolean getHasMore( ) {
		return this.hasMore;
	}

	public void setHospitalList(List<RegisterHospitalInfoDTO> hospitalList) {
		this.hospitalList = hospitalList;
	}
	public List<RegisterHospitalInfoDTO> getHospitalList( ) {
		return this.hospitalList;
	}

	public void setIsvDisplay(RegisterIsvDisplayVO isvDisplay) {
		this.isvDisplay = isvDisplay;
	}
	public RegisterIsvDisplayVO getIsvDisplay( ) {
		return this.isvDisplay;
	}

	public void setPageKey(String pageKey) {
		this.pageKey = pageKey;
	}
	public String getPageKey( ) {
		return this.pageKey;
	}

	public void setResProp(String resProp) {
		this.resProp = resProp;
	}
	public String getResProp( ) {
		return this.resProp;
	}

	public void setSecondPageKey(String secondPageKey) {
		this.secondPageKey = secondPageKey;
	}
	public String getSecondPageKey( ) {
		return this.secondPageKey;
	}

	public void setSortType(String sortType) {
		this.sortType = sortType;
	}
	public String getSortType( ) {
		return this.sortType;
	}

	public void setTotalCount(Long totalCount) {
		this.totalCount = totalCount;
	}
	public Long getTotalCount( ) {
		return this.totalCount;
	}

	public void setType(String type) {
		this.type = type;
	}
	public String getType( ) {
		return this.type;
	}

}
