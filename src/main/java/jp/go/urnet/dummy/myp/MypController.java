package jp.go.urnet.dummy.myp;

import jp.go.urnet.dummy.common.service.NexusService;
import jp.go.urnet.dummy.common.util.DateUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * MYPシステムのコントローラークラス
 * /myp/エンドポイントを提供する
 */
@Controller
public class MypController {

    @Autowired
    private NexusService nexusService;

    /**
     * MYPシステムのメインページを表示する
     * 
     * @param model ビューモデル
     * @return ビューテンプレート名
     */
    @GetMapping("/myp/")
    public String index(Model model) {
        model.addAttribute("title", "dummy-Backend-myp");
        model.addAttribute("systemDate", DateUtil.getSystemDate());
        model.addAttribute("nexusEnv", nexusService.getNexusEnv());
        model.addAttribute("isCrm", nexusService.isCrm());
        model.addAttribute("isMyp", nexusService.isMyp());
        return "index";
    }
}
