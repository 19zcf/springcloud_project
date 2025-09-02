package com.heima.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.heima.domain.po.Item;
import com.heima.dto.ItemDTO;
import com.heima.dto.OrderDetailDTO;


import java.util.Collection;
import java.util.List;

/**
 * <p>
 * 商品表 服务类
 * </p>
 *
 * @author 虎哥
 * @since 2023-05-05
 */
public interface IItemService extends IService<Item> {

    void deductStock(List<OrderDetailDTO> items);

    List<ItemDTO> queryItemByIds(Collection<Long> ids);
}
