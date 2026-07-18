package com.itheima.service.imp;

import com.itheima.mapper.DeptMapper;
import com.itheima.mapper.EmpMapper;
import com.itheima.pojo.Dept;
import com.itheima.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DeptServiceImp implements DeptService {

    @Autowired
    private DeptMapper deptMapper;

    @Autowired
    private EmpMapper empMapper;

    @Override
    public List<Dept> list(){


    return deptMapper.list();
}

@Transactional
    @Override
    public void delete(Integer id){

        deptMapper.delete(id);
int i=1/0;
        empMapper.deleteById(id);


    }
  @Override
   public void   add(Dept dept){
        dept.setCreateTime(LocalDateTime.now());
        dept.setUpdateTime(LocalDateTime.now());
        deptMapper.insert(dept);


  }

    @Override
    public void modify(Dept dept) {
        dept.setCreateTime(LocalDateTime.now());
        dept.setUpdateTime(LocalDateTime.now());
        deptMapper.modify(dept);

    }
@Override
public Dept getByID(Integer id){
        Dept dept=deptMapper.getByID(id);
    return dept;
}

}
