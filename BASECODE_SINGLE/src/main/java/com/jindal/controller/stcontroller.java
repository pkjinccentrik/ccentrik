package com.jindal.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.jindal.entity.student;
import com.jindal.service.stservice;
@RestController
@RequestMapping("/stud")	
public class stcontroller {

	
student student ;	
@Autowired
stservice stservice ;
//API_GET_ENTITY_SET	


@RequestMapping( method = RequestMethod.GET  )
public List<student> getdata( ) 
{

return	stservice.getdata() ;
}


@RequestMapping( method = RequestMethod.POST  )
public student postdata(@RequestBody student mystudent)
{

return stservice.postdata(mystudent) ;	
}

@RequestMapping(  value = "/{id}" , method = RequestMethod.PUT  )
public student puttdata(@PathVariable long id , @RequestBody student mystudent)
{

return stservice.putdata(id, mystudent)	;
}


@RequestMapping(value = "/{id}", method = RequestMethod.DELETE)
public String deletedata(@PathVariable long id) {
    return stservice.deletedata(id);
}

@RequestMapping(value = "/searchphone", method = RequestMethod.GET)
public List<student> searchByphone(@RequestParam String phone) 
{
    return stservice.findphone(phone);
}

}
