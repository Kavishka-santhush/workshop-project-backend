package com.omis.workshopManagementSystemOUSL.service.item.Imple;

import com.omis.workshopManagementSystemOUSL.models.ItemUser.ItemUser;
import com.omis.workshopManagementSystemOUSL.payload.response.user_responce.UserDetailsFullDTO;
import com.omis.workshopManagementSystemOUSL.repository.item.ItemUserRepository;
import com.omis.workshopManagementSystemOUSL.service.item.ItemUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ItemUserServiceImpl implements ItemUserService {

    @Autowired
    private ItemUserRepository itemUserRepository;

    @Override
    public UserDetailsFullDTO getCurrentOwnerByItemId(Long itemId) {
        Optional<ItemUser> itemUser = itemUserRepository.findCurrentByItemId(itemId);
        if (itemUser.isPresent()) {
            UserDetailsFullDTO userDetails = new UserDetailsFullDTO();
            userDetails.setFullName(itemUser.get().getUser().getFullName());
            userDetails.setPhone(itemUser.get().getUser().getPhoneNo());
            userDetails.setExtensionNo(itemUser.get().getUser().getExtensionNo());
            userDetails.setEmail(itemUser.get().getUser().getEmail());
            userDetails.setDepartment(itemUser.get().getUser().getDepartment().getDepartmentName());
            userDetails.setUserId(itemUser.get().getUser().getUserId());
            return userDetails;
        }
        return null;
    }
}