package com.example.koppla.service;
import com.example.koppla.entity.Item;
import com.example.koppla.repository.ItemRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ItemServiceTest {

    private ItemRepository itemRepository;
    private ItemService itemService;

    @BeforeEach
    void setUp() {
        itemRepository = Mockito.mock(ItemRepository.class);
        itemService = new ItemService(itemRepository);
    }

    @Test
    void testFindAll() {
        when(itemRepository.findAll()).thenReturn(List.of(new Item("1", "Name", "Desc")));

        List<Item> items = itemService.findAll();

        assertFalse(items.isEmpty());
        assertEquals("Name", items.get(0).getName());
        verify(itemRepository, times(1)).findAll();
    }

    @Test
    void testFindById() {
        Item item = new Item("1", "Name", "Desc");
        when(itemRepository.findById("1")).thenReturn(Optional.of(item));

        Optional<Item> found = itemService.findById("1");

        assertTrue(found.isPresent());
        assertEquals("Name", found.get().getName());
        verify(itemRepository, times(1)).findById("1");
    }

    @Test
    void testSave() {
        Item item = new Item("1", "Name", "Desc");
        when(itemRepository.save(item)).thenReturn(item);

        Item saved = itemService.save(item);

        assertEquals("Name", saved.getName());
        verify(itemRepository, times(1)).save(item);
    }
}