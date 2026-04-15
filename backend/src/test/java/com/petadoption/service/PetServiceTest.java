package com.petadoption.service;
import com.petadoption.common.BusinessException;
import com.petadoption.common.PageResult;
import com.petadoption.dto.PetQueryDTO;
import com.petadoption.entity.Pet;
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
import static org.mockito.Mockito.when;
@ExtendWith(MockitoExtension.class)
class PetServiceTest {
    @Mock private PetMapper petMapper;
    @InjectMocks private PetService petService;
    @Test @DisplayName("query pets") void queryPets() {
        Pet p1 = new Pet(); p1.setId(1L); p1.setName("a");
        Pet p2 = new Pet(); p2.setId(2L); p2.setName("b");
        when(petMapper.findByCondition(any())).thenReturn(Arrays.asList(p1, p2));
        when(petMapper.countByCondition(any())).thenReturn(2L);
        PageResult<Pet> r = petService.queryPets(new PetQueryDTO());
        assertEquals(2, r.getTotal()); assertEquals(2, r.getRecords().size());
    }
    @Test @DisplayName("detail ok") void detail_ok() {
        Pet p = new Pet(); p.setId(1L); p.setName("x"); p.setBreed("cat");
        when(petMapper.findById(1L)).thenReturn(p);
        Pet r = petService.getDetail(1L); assertEquals("x", r.getName()); assertEquals("cat", r.getBreed());
    }
    @Test @DisplayName("detail 404") void detail_404() {
        when(petMapper.findById(999L)).thenReturn(null);
        assertThrows(BusinessException.class, () -> petService.getDetail(999L));
    }
    @Test @DisplayName("breeds") void breeds() {
        when(petMapper.findAllBreeds()).thenReturn(Arrays.asList("a", "b", "c"));
        List<String> r = petService.getAllBreeds(); assertEquals(3, r.size()); assertTrue(r.contains("a"));
    }
}
