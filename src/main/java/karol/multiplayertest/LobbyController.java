package karol.multiplayertest;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class LobbyController {

    @PostMapping("/create")
    public void createLobby(){

    }

    @PostMapping("/join/{code}")
    public void joinLobby(@PathVariable String code){

    }
}
