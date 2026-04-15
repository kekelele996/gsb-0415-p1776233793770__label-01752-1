package com.petadoption.service;
import com.petadoption.common.BusinessException;
import com.petadoption.dto.AdoptionApplyDTO;
import com.petadoption.entity.AdoptionApplication;
import com.petadoption.entity.Pet;
import com.petadoption.mapper.AdoptionMapper;
import com.petadoption.mapper.PetMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
@ExtendWith(MockitoExtension.class)
class AdoptionServiceTest {
    @Mock private AdoptionMapper adoptionMapper;
    @Mock private PetMapper petMapper;
    @InjectMocks private AdoptionService adoptionService;
    @Test @DisplayName("apply ok") void apply_ok() {
        Pet p = new Pet(); p.setId(1L); p.setStatus("available");
        when(petMapper.findById(1L)).thenReturn(p); when(adoptionMapper.findByUserIdAndPetId(1L, 1L)).thenReturn(null);
        when(adoptionMapper.insert(any())).thenReturn(1); when(petMapper.updateStatus(eq(1L), eq("pending"))).thenReturn(1);
        AdoptionApplyDTO d = new AdoptionApplyDTO(); d.setPetId(1L); d.setReason("like"); d.setHousingType("apt");
        AdoptionApplication r = adoptionService.apply(1L, d); assertNotNull(r); assertEquals("pending", r.getStatus()); verify(petMapper).updateStatus(1L, "pending");
    }
    @Test @DisplayName("apply pet 404") void apply_pet404() {
        when(petMapper.findById(999L)).thenReturn(null);
        AdoptionApplyDTO d = new AdoptionApplyDTO(); d.setPetId(999L); d.setReason("t"); d.setHousingType("a");
        assertThrows(BusinessException.class, () -> adoptionService.apply(1L, d));
    }
    @Test @DisplayName("apply not available") void apply_notAvail() {
        Pet p = new Pet(); p.setId(1L); p.setStatus("adopted"); when(petMapper.findById(1L)).thenReturn(p);
        AdoptionApplyDTO d = new AdoptionApplyDTO(); d.setPetId(1L); d.setReason("t"); d.setHousingType("a");
        assertThrows(BusinessException.class, () -> adoptionService.apply(1L, d));
    }
    @Test @DisplayName("apply dup") void apply_dup() {
        Pet p = new Pet(); p.setId(1L); p.setStatus("available"); when(petMapper.findById(1L)).thenReturn(p);
        when(adoptionMapper.findByUserIdAndPetId(1L, 1L)).thenReturn(new AdoptionApplication());
        AdoptionApplyDTO d = new AdoptionApplyDTO(); d.setPetId(1L); d.setReason("t"); d.setHousingType("a");
        assertThrows(BusinessException.class, () -> adoptionService.apply(1L, d));
    }
    @Test @DisplayName("cancel ok") void cancel_ok() {
        AdoptionApplication a = new AdoptionApplication(); a.setId(1L); a.setUserId(1L); a.setPetId(2L); a.setStatus("pending");
        when(adoptionMapper.findById(1L)).thenReturn(a);
        when(adoptionMapper.updateStatus(1L, "cancelled")).thenReturn(1); when(petMapper.updateStatus(2L, "available")).thenReturn(1);
        adoptionService.cancel(1L, 1L); verify(adoptionMapper).updateStatus(1L, "cancelled"); verify(petMapper).updateStatus(2L, "available");
    }
    @Test @DisplayName("cancel not owner") void cancel_notOwner() {
        AdoptionApplication a = new AdoptionApplication(); a.setId(1L); a.setUserId(2L); a.setStatus("pending");
        when(adoptionMapper.findById(1L)).thenReturn(a);
        assertThrows(BusinessException.class, () -> adoptionService.cancel(1L, 1L));
    }
    @Test @DisplayName("cancel not pending") void cancel_notPending() {
        AdoptionApplication a = new AdoptionApplication(); a.setId(1L); a.setUserId(1L); a.setStatus("approved");
        when(adoptionMapper.findById(1L)).thenReturn(a);
        assertThrows(BusinessException.class, () -> adoptionService.cancel(1L, 1L));
    }
    @Test @DisplayName("my apps") void myApps() {
        when(adoptionMapper.findByUserId(1L)).thenReturn(Arrays.asList(new AdoptionApplication(), new AdoptionApplication()));
        List<AdoptionApplication> r = adoptionService.getMyApplications(1L); assertEquals(2, r.size());
    }
}
