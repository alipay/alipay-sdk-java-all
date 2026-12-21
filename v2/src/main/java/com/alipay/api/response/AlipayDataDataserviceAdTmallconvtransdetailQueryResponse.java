package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;
import com.alipay.api.domain.TmallConvTransDetail;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.data.dataservice.ad.tmallconvtransdetail.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-17 14:33:05
 */
public class AlipayDataDataserviceAdTmallconvtransdetailQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 5654234797262776242L;

	/** 
	 * null
	 */
	@ApiListField("data_list")
	@ApiField("tmall_conv_trans_detail")
	private List<TmallConvTransDetail> dataList;

	/** 
	 * 分页查询的记录总条数；
	 */
	@ApiField("total")
	private Long total;

	public void setDataList(List<TmallConvTransDetail> dataList) {
		this.dataList = dataList;
	}
	public List<TmallConvTransDetail> getDataList( ) {
		return this.dataList;
	}

	public void setTotal(Long total) {
		this.total = total;
	}
	public Long getTotal( ) {
		return this.total;
	}

}
