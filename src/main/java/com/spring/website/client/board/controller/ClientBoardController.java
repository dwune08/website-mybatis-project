package com.spring.website.client.board.controller;

import com.spring.website.board.dto.BoardDTO;
import com.spring.website.board.service.BoardService;
import com.spring.website.common.dto.PageRequestDTO;
import com.spring.website.common.dto.PageResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/board")
@RequiredArgsConstructor
public class ClientBoardController {
    private final BoardService boardService;
    /*
    @GetMapping("/list")
    public String list(Model model) {
        List<BoardDTO> boardList = boardService.boardList();
        model.addAttribute("boardList", boardList);
        return "client/board/list";
    }
         */

    @GetMapping("/write")
    public String writeForm(Model model) {
        model.addAttribute("board", new BoardDTO());
        return "client/board/write";
    }

    @PostMapping("/write")
    public String write(BoardDTO boardDTO) {
        boardService.boardInsert(boardDTO);
        return "redirect:/board/list";
    }

    /*
    @GetMapping("/{boardNumber}")
    public String boardDetail(@PathVariable int boardNumber, Model model) {
        BoardDTO boardDTO = boardService.boardDetail(boardNumber);
        model.addAttribute("board", boardDTO);
        return "client/board/detail";
    } */

    @GetMapping("/{boardNumber}")
    public String boardDetail(@PathVariable int boardNumber, @ModelAttribute PageRequestDTO pageRequestDTO, Model model) {
        BoardDTO boardDTO = boardService.boardDetail(boardNumber);
        model.addAttribute("board", boardDTO);
        model.addAttribute("pageRequestDTO", pageRequestDTO);
        return "client/board/detail";
    }

    @GetMapping("/{boardNumber}/update")
    public String updateForm(@PathVariable int boardNumber, Model model) {
        BoardDTO boardDTO = boardService.updateForm(boardNumber);
        model.addAttribute("board", boardDTO);
        return "client/board/update";
    }

    @PostMapping("/update")
    public String boardUpdate(BoardDTO boardDTO) {
        boardService.boardUpdate(boardDTO);
        return "redirect:/board/" +  boardDTO.getBoardNumber();
    }

    @PostMapping("/delete")
    public String boardDelete(int boardNumber) {
        boardService.boardDelete(boardNumber);
        return "redirect:/board/list";
    }

    @PostMapping("/password-confirm")
    @ResponseBody
    public boolean passwordConfirm(BoardDTO boardDTO) {
        return boardService.passwordConfirm(boardDTO);
    }

    @GetMapping("/list")
    /*public String boardList(Model model) {
    List<BoardDTO> list = boardService.boardList();
    model.addAttribute("boardList", list);
    return "client/board/list";
    }*/

    public String boardList(PageRequestDTO pageRequestDTO, Model model) {
        PageResponseDTO<BoardDTO> pageResponse = boardService.selectBoardList(pageRequestDTO);
        model.addAttribute("pageResponse", pageResponse);
        return "client/board/list";
    }




}
