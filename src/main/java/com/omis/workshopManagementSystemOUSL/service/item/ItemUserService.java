package com.omis.workshopManagementSystemOUSL.service.item;

import com.omis.workshopManagementSystemOUSL.payload.response.user_responce.UserDetailsFullDTO;

public interface ItemUserService {
    UserDetailsFullDTO getCurrentOwnerByItemId(Long itemId);
}